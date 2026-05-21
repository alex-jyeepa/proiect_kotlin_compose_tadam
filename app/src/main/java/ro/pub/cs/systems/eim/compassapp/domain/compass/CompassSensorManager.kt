package ro.pub.cs.systems.eim.compassapp.domain.compass

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import ro.pub.cs.systems.eim.compassapp.data.model.CompassState
import ro.pub.cs.systems.eim.compassapp.data.model.Direction
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

@Singleton
class CompassSensorManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    fun azimuthFlow(): Flow<CompassState> = callbackFlow {
        val rotationVector = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
        val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val magnetometer = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)

        if (rotationVector == null && (accelerometer == null || magnetometer == null)) {
            trySend(CompassState())
            awaitClose { }
            return@callbackFlow
        }

        val rotationMatrix = FloatArray(9)
        val orientation = FloatArray(3)

        var smoothedCos = Float.NaN
        var smoothedSin = Float.NaN

        fun emitAzimuth(rawAzimuthDeg: Float) {
            val rad = Math.toRadians(rawAzimuthDeg.toDouble())
            val c = cos(rad).toFloat()
            val s = sin(rad).toFloat()
            if (smoothedCos.isNaN()) {
                smoothedCos = c
                smoothedSin = s
            } else {
                smoothedCos += AZIMUTH_ALPHA * (c - smoothedCos)
                smoothedSin += AZIMUTH_ALPHA * (s - smoothedSin)
            }
            var azimuth = Math.toDegrees(atan2(smoothedSin, smoothedCos).toDouble()).toFloat()
            if (azimuth < 0f) azimuth += 360f
            trySend(CompassState(azimuth, directionFor(azimuth)))
        }

        val listener: SensorEventListener = if (rotationVector != null) {
            object : SensorEventListener {
                override fun onSensorChanged(event: SensorEvent) {
                    SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
                    SensorManager.getOrientation(rotationMatrix, orientation)
                    var azimuth = Math.toDegrees(orientation[0].toDouble()).toFloat()
                    if (azimuth < 0f) azimuth += 360f
                    emitAzimuth(azimuth)
                }
                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
            }
        } else {
            val gravity = FloatArray(3)
            val geomagnetic = FloatArray(3)
            val inclination = FloatArray(9)
            var hasGravity = false
            var hasGeomagnetic = false

            object : SensorEventListener {
                override fun onSensorChanged(event: SensorEvent) {
                    when (event.sensor.type) {
                        Sensor.TYPE_ACCELEROMETER -> {
                            if (!hasGravity) {
                                System.arraycopy(event.values, 0, gravity, 0, 3)
                                hasGravity = true
                            } else {
                                for (i in 0..2) gravity[i] += RAW_ALPHA * (event.values[i] - gravity[i])
                            }
                        }
                        Sensor.TYPE_MAGNETIC_FIELD -> {
                            if (!hasGeomagnetic) {
                                System.arraycopy(event.values, 0, geomagnetic, 0, 3)
                                hasGeomagnetic = true
                            } else {
                                for (i in 0..2) geomagnetic[i] += RAW_ALPHA * (event.values[i] - geomagnetic[i])
                            }
                        }
                    }
                    if (hasGravity && hasGeomagnetic &&
                        SensorManager.getRotationMatrix(rotationMatrix, inclination, gravity, geomagnetic)
                    ) {
                        SensorManager.getOrientation(rotationMatrix, orientation)
                        var azimuth = Math.toDegrees(orientation[0].toDouble()).toFloat()
                        if (azimuth < 0f) azimuth += 360f
                        emitAzimuth(azimuth)
                    }
                }
                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
            }
        }

        if (rotationVector != null) {
            sensorManager.registerListener(listener, rotationVector, SensorManager.SENSOR_DELAY_UI)
        } else {
            sensorManager.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_UI)
            sensorManager.registerListener(listener, magnetometer, SensorManager.SENSOR_DELAY_UI)
        }
        awaitClose { sensorManager.unregisterListener(listener) }
    }

    private fun directionFor(azimuth: Float): Direction = when {
        azimuth >= 337.5f || azimuth < 22.5f -> Direction.NORTH
        azimuth < 67.5f -> Direction.NORTHEAST
        azimuth < 112.5f -> Direction.EAST
        azimuth < 157.5f -> Direction.SOUTHEAST
        azimuth < 202.5f -> Direction.SOUTH
        azimuth < 247.5f -> Direction.SOUTHWEST
        azimuth < 292.5f -> Direction.WEST
        else -> Direction.NORTHWEST
    }

    companion object {
        private const val RAW_ALPHA = 0.2f
        private const val AZIMUTH_ALPHA = 0.25f
        const val DEFAULT_THRESHOLD_DEG = 15f
    }
}

fun bearingBetween(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Float {
    val dLon = Math.toRadians(lon2 - lon1)
    val l1 = Math.toRadians(lat1)
    val l2 = Math.toRadians(lat2)
    val y = Math.sin(dLon) * Math.cos(l2)
    val x = Math.cos(l1) * Math.sin(l2) - Math.sin(l1) * Math.cos(l2) * Math.cos(dLon)
    val deg = Math.toDegrees(Math.atan2(y, x)).toFloat()
    return ((deg + 360f) % 360f)
}

fun angularDistance(a: Float, b: Float): Float {
    val d = abs(a - b)
    return if (d > 180f) 360f - d else d
}
