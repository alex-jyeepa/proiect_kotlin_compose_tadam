package ro.pub.cs.systems.eim.compassapp.data.local.db

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "weather_cache")
data class WeatherEntity(
    @PrimaryKey val cityName: String,
    val temperature: Double,
    val condition: String,
    val humidity: Int,
    val windSpeed: Double,
    val fetchedAt: Long
)

@Entity(
    tableName = "sightings",
    indices = [Index("timestamp"), Index("cityName")]
)
data class SightingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val cityName: String,
    val distanceMeters: Float,
    val timestamp: Long
)
