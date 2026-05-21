package ro.pub.cs.systems.eim.compassapp.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherResponse(
    @SerialName("current_weather") val current: CurrentWeather,
    val hourly: HourlyData
)

@Serializable
data class CurrentWeather(
    val temperature: Double,
    @SerialName("windspeed") val windSpeed: Double,
    @SerialName("weathercode") val weatherCode: Int
)

@Serializable
data class HourlyData(
    @SerialName("relativehumidity_2m") val humidity: List<Int>
)
