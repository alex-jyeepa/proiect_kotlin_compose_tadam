package ro.pub.cs.systems.eim.compassapp.util


object Validators {

    private const val MAX_NAME_LENGTH = 50
    private val NAME_REGEX = Regex("^[\\p{L}\\p{N} '\\-./,]+$")

    sealed interface CityValidationError {
        data object NameBlank : CityValidationError
        data object NameTooLong : CityValidationError
        data object NameInvalidChars : CityValidationError
        data object LatOutOfRange : CityValidationError
        data object LngOutOfRange : CityValidationError
    }

    data class CleanCity(val name: String, val latitude: Double, val longitude: Double)

    fun validateCity(rawName: String, rawLat: String, rawLng: String): Result<CleanCity> {
        val name = rawName
            .replace(Regex("[\\p{Cntrl}]"), "")
            .replace(Regex("\\s+"), " ")
            .trim()

        if (name.isEmpty()) return Result.failure(IllegalArgumentException(CityValidationError.NameBlank.toString()))
        if (name.length > MAX_NAME_LENGTH) return Result.failure(IllegalArgumentException(CityValidationError.NameTooLong.toString()))
        if (!NAME_REGEX.matches(name)) return Result.failure(IllegalArgumentException(CityValidationError.NameInvalidChars.toString()))

        val lat = rawLat.trim().toDoubleOrNull()
            ?: return Result.failure(IllegalArgumentException(CityValidationError.LatOutOfRange.toString()))
        if (lat !in -90.0..90.0) return Result.failure(IllegalArgumentException(CityValidationError.LatOutOfRange.toString()))

        val lng = rawLng.trim().toDoubleOrNull()
            ?: return Result.failure(IllegalArgumentException(CityValidationError.LngOutOfRange.toString()))
        if (lng !in -180.0..180.0) return Result.failure(IllegalArgumentException(CityValidationError.LngOutOfRange.toString()))

        return Result.success(CleanCity(name, lat, lng))
    }
}
