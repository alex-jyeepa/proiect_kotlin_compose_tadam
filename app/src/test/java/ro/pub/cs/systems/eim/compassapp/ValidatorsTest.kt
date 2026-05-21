package ro.pub.cs.systems.eim.compassapp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import ro.pub.cs.systems.eim.compassapp.util.Validators
import ro.pub.cs.systems.eim.compassapp.util.Validators.CityValidationError

class ValidatorsTest {

    @Test
    fun `accepts a sensible city`() {
        val r = Validators.validateCity("București", "44.43", "26.10")
        assertTrue(r.isSuccess)
        val clean = r.getOrThrow()
        assertEquals("București", clean.name)
        assertEquals(44.43, clean.latitude, 0.0001)
        assertEquals(26.10, clean.longitude, 0.0001)
    }

    @Test
    fun `trims and collapses whitespace`() {
        val r = Validators.validateCity("   Cluj   Napoca  ", "46.77", "23.59")
        assertEquals("Cluj Napoca", r.getOrThrow().name)
    }

    @Test
    fun `strips control characters`() {
        val r = Validators.validateCity("Iași\u0007", "47.16", "27.59")
        assertTrue(r.isSuccess)
        assertEquals("Iași", r.getOrThrow().name)
    }

    @Test
    fun `rejects blank name`() {
        val r = Validators.validateCity("   ", "10", "10")
        assertTrue(r.isFailure)
        assertTrue(r.exceptionOrNull()!!.message!!.contains(CityValidationError.NameBlank.toString()))
    }

    @Test
    fun `rejects sql-ish punctuation`() {
        val r = Validators.validateCity("Robert'); DROP TABLE cities;--", "10", "10")
        assertTrue(r.isFailure)
    }

    @Test
    fun `rejects out of range latitude`() {
        val r = Validators.validateCity("Foo", "95", "10")
        assertTrue(r.isFailure)
    }

    @Test
    fun `rejects out of range longitude`() {
        val r = Validators.validateCity("Foo", "10", "-181")
        assertTrue(r.isFailure)
    }

    @Test
    fun `rejects non-numeric coordinates`() {
        val r = Validators.validateCity("Foo", "north", "ten")
        assertTrue(r.isFailure)
    }

    @Test
    fun `rejects overlong name`() {
        val r = Validators.validateCity("a".repeat(60), "0", "0")
        assertTrue(r.isFailure)
    }
}
