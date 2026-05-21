package ro.pub.cs.systems.eim.compassapp

import org.junit.Assert.assertEquals
import org.junit.Test
import ro.pub.cs.systems.eim.compassapp.data.model.WeatherCondition
import ro.pub.cs.systems.eim.compassapp.data.remote.describeWeather

class WeatherDescriptionTest {

    @Test fun `code 0 is Clear`() =
        assertEquals(WeatherCondition.CLEAR, describeWeather(0))

    @Test fun `codes 1 to 3 are Partly cloudy`() {
        (1..3).forEach { assertEquals(WeatherCondition.PARTLY_CLOUDY, describeWeather(it)) }
    }

    @Test fun `fog range`() {
        assertEquals(WeatherCondition.FOGGY, describeWeather(45))
        assertEquals(WeatherCondition.FOGGY, describeWeather(48))
    }

    @Test fun `drizzle range`() =
        assertEquals(WeatherCondition.DRIZZLE, describeWeather(55))

    @Test fun `rain range`() =
        assertEquals(WeatherCondition.RAIN, describeWeather(63))

    @Test fun `snow range`() =
        assertEquals(WeatherCondition.SNOW, describeWeather(73))

    @Test fun `rain showers`() =
        assertEquals(WeatherCondition.RAIN_SHOWERS, describeWeather(80))

    @Test fun `snow showers`() =
        assertEquals(WeatherCondition.SNOW_SHOWERS, describeWeather(85))

    @Test fun `thunderstorm range`() =
        assertEquals(WeatherCondition.THUNDERSTORM, describeWeather(95))

    @Test fun `unknown code`() =
        assertEquals(WeatherCondition.UNKNOWN, describeWeather(1000))
}
