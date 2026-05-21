package ro.pub.cs.systems.eim.compassapp.data.remote

import kotlinx.coroutines.withContext
import ro.pub.cs.systems.eim.compassapp.data.local.db.WeatherDao
import ro.pub.cs.systems.eim.compassapp.data.local.db.WeatherEntity
import ro.pub.cs.systems.eim.compassapp.data.model.City
import ro.pub.cs.systems.eim.compassapp.data.model.Weather
import ro.pub.cs.systems.eim.compassapp.data.model.WeatherCondition
import ro.pub.cs.systems.eim.compassapp.util.DispatcherProvider
import javax.inject.Inject
import javax.inject.Singleton

private const val MAX_CACHE_AGE_MS = 10 * 60 * 1000L

@Singleton
class WeatherRepository @Inject constructor(
    private val api: WeatherApi,
    private val weatherDao: WeatherDao,
    private val dispatchers: DispatcherProvider
) {
    suspend fun getWeather(city: City, forceRefresh: Boolean = false): Result<Weather> =
        withContext(dispatchers.io) {
            if (!forceRefresh) {
                weatherDao.getByCity(city.name)
                    ?.takeIf { System.currentTimeMillis() - it.fetchedAt <= MAX_CACHE_AGE_MS }
                    ?.let { return@withContext Result.success(it.toDomain()) }
            }
            runCatching {
                val response = api.getWeather(city.latitude, city.longitude)
                val weather = Weather(
                    temperature = response.current.temperature,
                    condition = describeWeather(response.current.weatherCode),
                    humidity = response.hourly.humidity.firstOrNull() ?: 0,
                    windSpeed = response.current.windSpeed
                )
                weatherDao.upsert(weather.toEntity(city.name))
                weather
            }
        }

    private fun WeatherEntity.toDomain() = Weather(
        temperature = temperature,
        condition = runCatching { WeatherCondition.valueOf(condition) }
            .getOrDefault(WeatherCondition.UNKNOWN),
        humidity = humidity,
        windSpeed = windSpeed,
        fetchedAt = fetchedAt
    )

    private fun Weather.toEntity(cityName: String) = WeatherEntity(
        cityName = cityName,
        temperature = temperature,
        condition = condition.name,
        humidity = humidity,
        windSpeed = windSpeed,
        fetchedAt = fetchedAt
    )
}

fun describeWeather(code: Int): WeatherCondition = when {
    code == 0 -> WeatherCondition.CLEAR
    code <= 3 -> WeatherCondition.PARTLY_CLOUDY
    code <= 48 -> WeatherCondition.FOGGY
    code <= 57 -> WeatherCondition.DRIZZLE
    code <= 67 -> WeatherCondition.RAIN
    code <= 77 -> WeatherCondition.SNOW
    code <= 82 -> WeatherCondition.RAIN_SHOWERS
    code <= 86 -> WeatherCondition.SNOW_SHOWERS
    code <= 99 -> WeatherCondition.THUNDERSTORM
    else -> WeatherCondition.UNKNOWN
}
