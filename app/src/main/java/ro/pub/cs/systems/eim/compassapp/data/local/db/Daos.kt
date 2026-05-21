package ro.pub.cs.systems.eim.compassapp.data.local.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {
    @Query("SELECT * FROM weather_cache WHERE cityName = :cityName LIMIT 1")
    suspend fun getByCity(cityName: String): WeatherEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: WeatherEntity)

    @Query("DELETE FROM weather_cache WHERE fetchedAt < :cutoff")
    suspend fun deleteOlderThan(cutoff: Long): Int
}

@Dao
interface SightingDao {
    @Query("SELECT * FROM sightings ORDER BY timestamp DESC LIMIT :limit")
    fun observeLatest(limit: Int = 100): Flow<List<SightingEntity>>

    @Query("SELECT * FROM sightings WHERE cityName = :cityName ORDER BY timestamp DESC LIMIT 1")
    suspend fun mostRecent(cityName: String): SightingEntity?

    @Insert
    suspend fun insert(entity: SightingEntity): Long

    @Query("DELETE FROM sightings")
    suspend fun clear(): Int
}
