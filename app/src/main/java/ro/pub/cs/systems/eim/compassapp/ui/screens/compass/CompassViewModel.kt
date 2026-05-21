package ro.pub.cs.systems.eim.compassapp.ui.screens.compass

import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ro.pub.cs.systems.eim.compassapp.data.firebase.UserDataRepository
import ro.pub.cs.systems.eim.compassapp.data.local.CitiesRepository
import ro.pub.cs.systems.eim.compassapp.data.local.PreferencesRepository
import ro.pub.cs.systems.eim.compassapp.data.local.UserPreferences
import ro.pub.cs.systems.eim.compassapp.data.local.db.SightingDao
import ro.pub.cs.systems.eim.compassapp.data.local.db.SightingEntity
import ro.pub.cs.systems.eim.compassapp.data.model.City
import ro.pub.cs.systems.eim.compassapp.data.model.CompassState
import ro.pub.cs.systems.eim.compassapp.data.model.Weather
import ro.pub.cs.systems.eim.compassapp.data.remote.WeatherRepository
import ro.pub.cs.systems.eim.compassapp.domain.compass.CompassSensorManager
import ro.pub.cs.systems.eim.compassapp.domain.compass.LocationProvider
import ro.pub.cs.systems.eim.compassapp.domain.compass.angularDistance
import ro.pub.cs.systems.eim.compassapp.domain.compass.bearingBetween
import ro.pub.cs.systems.eim.compassapp.util.DispatcherProvider
import javax.inject.Inject

data class DetectedCity(
    val city: City,
    val distanceMeters: Float,
    val isFavorite: Boolean
)

data class CompassUiState(
    val compass: CompassState = CompassState(),
    val location: Location? = null,
    val detected: List<DetectedCity> = emptyList(),
    val weather: Map<String, Weather> = emptyMap(),
    val prefs: UserPreferences = UserPreferences(),
    val locationPermissionGranted: Boolean = false
)

@HiltViewModel
class CompassViewModel @Inject constructor(
    private val sensor: CompassSensorManager,
    private val locationProvider: LocationProvider,
    private val citiesRepo: CitiesRepository,
    private val userDataRepo: UserDataRepository,
    private val prefsRepo: PreferencesRepository,
    private val weatherRepo: WeatherRepository,
    private val sightingDao: SightingDao,
    private val dispatchers: DispatcherProvider
) : ViewModel() {

    private val _state = MutableStateFlow(CompassUiState())
    val state: StateFlow<CompassUiState> = _state

    private val allCities: StateFlow<List<City>> = combine(
        flow { emit(citiesRepo.loadBundledCities()) },
        userDataRepo.customLocationsFlow()
    ) { bundled, custom -> bundled + custom }
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    private val favorites: StateFlow<Set<String>> = userDataRepo.favoritesFlow()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptySet())

    init {
        sensor.azimuthFlow()
            .onEach { c -> _state.update { it.copy(compass = c) } }
            .launchIn(viewModelScope)

        locationProvider.locationFlow()
            .onEach { loc -> _state.update { it.copy(location = loc, locationPermissionGranted = true) } }
            .launchIn(viewModelScope)

        prefsRepo.preferences
            .onEach { p -> _state.update { it.copy(prefs = p) } }
            .launchIn(viewModelScope)

        combine(_state, allCities, favorites) { ui, cities, favs -> Triple(ui, cities, favs) }
            .onEach { (ui, cities, favs) ->
                val loc = ui.location ?: return@onEach
                val detected = computeDetected(
                    location = loc,
                    azimuth = ui.compass.azimuthDegrees,
                    cities = cities,
                    favorites = favs,
                    threshold = ui.prefs.detectionThresholdDegrees,
                    onlyFavorites = ui.prefs.onlyShowFavorites
                )
                if (detected != ui.detected) {
                    _state.update { it.copy(detected = detected) }
                    if (ui.prefs.showWeather) refreshWeatherFor(detected.map { it.city })
                    logSightings(detected)
                }
            }
            .launchIn(viewModelScope)
    }

    fun onLocationPermissionGranted() {
        _state.update { it.copy(locationPermissionGranted = true) }
        locationProvider.locationFlow()
            .onEach { loc -> _state.update { it.copy(location = loc) } }
            .launchIn(viewModelScope)
    }

    private fun computeDetected(
        location: Location,
        azimuth: Float,
        cities: List<City>,
        favorites: Set<String>,
        threshold: Float,
        onlyFavorites: Boolean
    ): List<DetectedCity> {
        val results = ArrayList<DetectedCity>()
        for (city in cities) {
            if (onlyFavorites && city.name !in favorites && !city.isCustom) continue
            val bearing = bearingBetween(location.latitude, location.longitude, city.latitude, city.longitude)
            if (angularDistance(azimuth, bearing) <= threshold) {
                val out = FloatArray(1)
                Location.distanceBetween(
                    location.latitude, location.longitude,
                    city.latitude, city.longitude, out
                )
                results += DetectedCity(
                    city = city,
                    distanceMeters = out[0],
                    isFavorite = city.name in favorites || city.isCustom
                )
            }
        }
        return results.sortedBy { it.distanceMeters }
    }

    private fun refreshWeatherFor(cities: List<City>) {
        viewModelScope.launch(dispatchers.io) {
            for (city in cities) {
                val existing = _state.value.weather[city.name]
                if (existing != null && !existing.isStale()) continue
                weatherRepo.getWeather(city).onSuccess { w ->
                    _state.update { it.copy(weather = it.weather + (city.name to w)) }
                }
            }
        }
    }

    private fun logSightings(detected: List<DetectedCity>) {
        if (detected.isEmpty()) return
        viewModelScope.launch(dispatchers.io) {
            val now = System.currentTimeMillis()
            for (d in detected) {
                // Cooldown: don't insert another row for the same city within 60 s.
                val mostRecent = sightingDao.mostRecent(d.city.name)
                if (mostRecent != null && now - mostRecent.timestamp < SIGHTING_COOLDOWN_MS) continue
                sightingDao.insert(
                    SightingEntity(
                        cityName = d.city.name,
                        distanceMeters = d.distanceMeters,
                        timestamp = now
                    )
                )
            }
        }
    }

    companion object {
        private const val SIGHTING_COOLDOWN_MS = 60_000L
    }
}
