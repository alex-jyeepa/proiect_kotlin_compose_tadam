package ro.pub.cs.systems.eim.compassapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Query
import ro.pub.cs.systems.eim.compassapp.data.remote.dto.WeatherResponse

interface WeatherApi {
    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current_weather") currentWeather: Boolean = true,
        @Query("hourly") hourly: String = "relativehumidity_2m",
        @Query("forecast_days") forecastDays: Int = 1
    ): WeatherResponse
}
