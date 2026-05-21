package ro.pub.cs.systems.eim.compassapp

import org.junit.Assert.assertEquals
import org.junit.Test
import ro.pub.cs.systems.eim.compassapp.data.model.DistanceUnit

class DistanceUnitTest {

    @Test
    fun `kilometers formats 1500 meters as 2 km`() {
        // Rounded via %.0f → "2 km"
        assertEquals("2 km", DistanceUnit.KILOMETERS.format(1500f))
    }

    @Test
    fun `kilometers formats 10000 meters as 10 km`() {
        assertEquals("10 km", DistanceUnit.KILOMETERS.format(10_000f))
    }

    @Test
    fun `miles formats roughly`() {
        // 1609.344 m == 1 mi
        assertEquals("1 mi", DistanceUnit.MILES.format(1609.344f))
        assertEquals("10 mi", DistanceUnit.MILES.format(16_093.44f))
    }

    @Test
    fun `zero meters formats as zero unit`() {
        assertEquals("0 km", DistanceUnit.KILOMETERS.format(0f))
        assertEquals("0 mi", DistanceUnit.MILES.format(0f))
    }
}
