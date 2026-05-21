package ro.pub.cs.systems.eim.compassapp

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import ro.pub.cs.systems.eim.compassapp.data.local.db.WeatherDao
import ro.pub.cs.systems.eim.compassapp.data.local.db.WeatherEntity
import ro.pub.cs.systems.eim.compassapp.data.model.City
import ro.pub.cs.systems.eim.compassapp.data.model.WeatherCondition
import ro.pub.cs.systems.eim.compassapp.data.remote.WeatherApi
import ro.pub.cs.systems.eim.compassapp.data.remote.WeatherRepository
import ro.pub.cs.systems.eim.compassapp.data.remote.dto.CurrentWeather
import ro.pub.cs.systems.eim.compassapp.data.remote.dto.HourlyData
import ro.pub.cs.systems.eim.compassapp.data.remote.dto.WeatherResponse
import ro.pub.cs.systems.eim.compassapp.util.DispatcherProvider

@OptIn(ExperimentalCoroutinesApi::class)
class WeatherRepositoryTest {

    private val testDispatcher = StandardTestDispatcher()
    private val dispatchers = object : DispatcherProvider {
        override val main = testDispatcher
        override val default = testDispatcher
        override val io = testDispatcher
    }

    private val city = City("Bucharest", 44.4268, 26.1025)

    @Test
    fun `returns cached value when fresh and skips network`() = runTest(testDispatcher) {
        val api = mockk<WeatherApi>()
        val dao = mockk<WeatherDao>()
        val freshEntity = WeatherEntity(
            cityName = "Bucharest", temperature = 20.0, condition = WeatherCondition.CLEAR.name,
            humidity = 50, windSpeed = 3.0, fetchedAt = System.currentTimeMillis()
        )
        coEvery { dao.getByCity("Bucharest") } returns freshEntity

        val repo = WeatherRepository(api, dao, dispatchers)
        val result = repo.getWeather(city)

        assertTrue(result.isSuccess)
        assertEquals(20.0, result.getOrThrow().temperature, 0.001)
        assertEquals(WeatherCondition.CLEAR, result.getOrThrow().condition)
        coVerify(exactly = 0) { api.getWeather(any(), any(), any(), any(), any()) }
    }

    @Test
    fun `fetches and upserts on cache miss`() = runTest(testDispatcher) {
        val api = mockk<WeatherApi>()
        val dao = mockk<WeatherDao>(relaxUnitFun = true)
        coEvery { dao.getByCity("Bucharest") } returns null
        coEvery { api.getWeather(any(), any(), any(), any(), any()) } returns WeatherResponse(
            current = CurrentWeather(temperature = 18.5, windSpeed = 2.1, weatherCode = 0),
            hourly = HourlyData(humidity = listOf(55, 56, 57))
        )

        val repo = WeatherRepository(api, dao, dispatchers)
        val result = repo.getWeather(city)

        assertTrue(result.isSuccess)
        assertEquals(WeatherCondition.CLEAR, result.getOrThrow().condition)
        coVerify(exactly = 1) { dao.upsert(any()) }
    }

    @Test
    fun `forceRefresh bypasses cache`() = runTest(testDispatcher) {
        val api = mockk<WeatherApi>()
        val dao = mockk<WeatherDao>(relaxUnitFun = true)
        val freshEntity = WeatherEntity(
            "Bucharest", 1.0, WeatherCondition.RAIN.name, 1, 1.0, System.currentTimeMillis()
        )
        coEvery { dao.getByCity("Bucharest") } returns freshEntity
        coEvery { api.getWeather(any(), any(), any(), any(), any()) } returns WeatherResponse(
            current = CurrentWeather(temperature = 25.0, windSpeed = 5.0, weatherCode = 3),
            hourly = HourlyData(humidity = listOf(60))
        )

        val repo = WeatherRepository(api, dao, dispatchers)
        val result = repo.getWeather(city, forceRefresh = true)

        assertEquals(25.0, result.getOrThrow().temperature, 0.001)
        assertEquals(WeatherCondition.PARTLY_CLOUDY, result.getOrThrow().condition)
        coVerify(exactly = 1) { api.getWeather(any(), any(), any(), any(), any()) }
    }
}
