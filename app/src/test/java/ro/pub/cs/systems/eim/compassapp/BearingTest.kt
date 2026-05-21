package ro.pub.cs.systems.eim.compassapp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import ro.pub.cs.systems.eim.compassapp.domain.compass.angularDistance
import ro.pub.cs.systems.eim.compassapp.domain.compass.bearingBetween

class BearingTest {

    @Test
    fun `bearing from Bucharest to north pole is approximately 0 degrees`() {
        val bearing = bearingBetween(44.4268, 26.1025, 89.99, 26.1025)
        // Same longitude, north of us → bearing ≈ 0
        assertTrue("expected near 0, got $bearing", bearing < 1f || bearing > 359f)
    }

    @Test
    fun `bearing from Bucharest to point due east is approximately 90 degrees`() {
        val bearing = bearingBetween(44.4268, 26.1025, 44.4268, 27.1025)
        // At ~44° N, due east departure is ≈ 90° but rhumb-vs-greatcircle diverges very slightly.
        assertEquals(90f, bearing, 1.0f)
    }

    @Test
    fun `bearing is always in 0 to 360`() {
        val cases = listOf(
            Triple(0.0, 0.0, Pair(10.0, 10.0)),
            Triple(45.0, 45.0, Pair(-45.0, -45.0)),
            Triple(-10.0, 170.0, Pair(10.0, -170.0))
        )
        for ((lat, lon, dest) in cases) {
            val b = bearingBetween(lat, lon, dest.first, dest.second)
            assertTrue("bearing $b out of [0, 360)", b in 0f..359.9999f)
        }
    }

    @Test
    fun `angularDistance handles wrap`() {
        assertEquals(10f, angularDistance(355f, 5f), 0.001f)
        assertEquals(10f, angularDistance(5f, 355f), 0.001f)
        assertEquals(180f, angularDistance(0f, 180f), 0.001f)
        assertEquals(0f, angularDistance(123f, 123f), 0.001f)
        assertEquals(45f, angularDistance(10f, 55f), 0.001f)
    }

    @Test
    fun `angularDistance is symmetric`() {
        val pairs = listOf(0f to 100f, 30f to 350f, 270f to 90f, 1f to 359f)
        for ((a, b) in pairs) {
            assertEquals(angularDistance(a, b), angularDistance(b, a), 0.001f)
        }
    }
}
