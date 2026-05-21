package ro.pub.cs.systems.eim.compassapp.data.model

data class CompassState(
    val azimuthDegrees: Float = 0f,
    val direction: Direction? = null
)

enum class Direction {
    NORTH, NORTHEAST, EAST, SOUTHEAST,
    SOUTH, SOUTHWEST, WEST, NORTHWEST
}

enum class DistanceUnit(val label: String, val factorFromMeters: Double) {
    KILOMETERS("km", 1.0 / 1000.0),
    MILES("mi", 1.0 / 1609.344);

    fun format(meters: Float): String = "%.0f %s".format(meters * factorFromMeters, label)
}
