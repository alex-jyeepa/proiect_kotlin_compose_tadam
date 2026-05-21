package ro.pub.cs.systems.eim.compassapp.data.model

data class Weather(
    val temperature: Double,
    val condition: WeatherCondition,
    val humidity: Int,
    val windSpeed: Double,
    val fetchedAt: Long = System.currentTimeMillis()
) {
    fun isStale(maxAgeMs: Long = 10 * 60 * 1000L): Boolean =
        System.currentTimeMillis() - fetchedAt > maxAgeMs
}

enum class WeatherCondition {
    CLEAR, PARTLY_CLOUDY, FOGGY, DRIZZLE, RAIN, SNOW,
    RAIN_SHOWERS, SNOW_SHOWERS, THUNDERSTORM, UNKNOWN
}
