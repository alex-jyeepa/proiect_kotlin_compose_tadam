package ro.pub.cs.systems.eim.compassapp.ui.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ro.pub.cs.systems.eim.compassapp.data.firebase.UserDataRepository
import ro.pub.cs.systems.eim.compassapp.data.local.CitiesRepository
import ro.pub.cs.systems.eim.compassapp.data.model.City
import ro.pub.cs.systems.eim.compassapp.util.DispatcherProvider
import ro.pub.cs.systems.eim.compassapp.util.Validators
import javax.inject.Inject

data class FavoritesUiState(
    val bundled: List<Pair<City, Boolean>> = emptyList(),
    val custom: List<City> = emptyList(),
    val errorMessage: String? = null
)

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val citiesRepo: CitiesRepository,
    private val userDataRepo: UserDataRepository,
    private val dispatchers: DispatcherProvider
) : ViewModel() {

    private val errorFlow = MutableStateFlow<String?>(null)

    val state: StateFlow<FavoritesUiState> = combine(
        flow { emit(citiesRepo.loadBundledCities()) },
        userDataRepo.favoritesFlow(),
        userDataRepo.customLocationsFlow(),
        errorFlow
    ) { bundled, favs, custom, err ->
        FavoritesUiState(
            bundled = bundled.map { it to (it.name in favs) },
            custom = custom,
            errorMessage = err
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), FavoritesUiState())

    fun toggleFavorite(name: String, makeFavorite: Boolean) {
        viewModelScope.launch {
            withContext(dispatchers.io) {
                runCatching { userDataRepo.toggleFavorite(name, makeFavorite) }
                    .onFailure { errorFlow.value = it.message }
            }
        }
    }

    fun addCustomLocation(rawName: String, rawLat: String, rawLng: String): Boolean {
        val validated = Validators.validateCity(rawName, rawLat, rawLng)
        validated.fold(
            onFailure = { errorFlow.value = it.message; return false },
            onSuccess = { clean ->
                viewModelScope.launch {
                    withContext(dispatchers.io) {
                        runCatching {
                            userDataRepo.addCustomLocation(clean.name, clean.latitude, clean.longitude)
                        }.onFailure { errorFlow.value = it.message }
                    }
                }
            }
        )
        return true
    }

    fun removeCustom(id: String) {
        viewModelScope.launch {
            withContext(dispatchers.io) {
                runCatching { userDataRepo.removeCustomLocation(id) }
                    .onFailure { errorFlow.value = it.message }
            }
        }
    }

    fun clearError() { errorFlow.value = null }
}
