package ro.pub.cs.systems.eim.compassapp.data.local

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import ro.pub.cs.systems.eim.compassapp.data.model.City
import ro.pub.cs.systems.eim.compassapp.util.DispatcherProvider
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CitiesRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val json: Json,
    private val dispatchers: DispatcherProvider
) {
    @Volatile private var cached: List<City>? = null

    suspend fun loadBundledCities(): List<City> = withContext(dispatchers.io) {
        cached?.let { return@withContext it }
        val raw = context.assets.open("cities.json").bufferedReader().use { it.readText() }
        val parsed: List<City> = json.decodeFromString(raw)
        cached = parsed
        parsed
    }
}
