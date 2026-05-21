package ro.pub.cs.systems.eim.compassapp.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ro.pub.cs.systems.eim.compassapp.data.model.DistanceUnit
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "user_prefs")

enum class ThemeMode { SYSTEM, LIGHT, DARK }
enum class AppLanguage(val tag: String) { ENGLISH("en"), ROMANIAN("ro") }

data class UserPreferences(
    val showWeather: Boolean = true,
    val detectionThresholdDegrees: Float = 15f,
    val distanceUnit: DistanceUnit = DistanceUnit.KILOMETERS,
    val onlyShowFavorites: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val dynamicColor: Boolean = true,
    val language: AppLanguage = AppLanguage.ENGLISH
)

@Singleton
class PreferencesRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val SHOW_WEATHER = booleanPreferencesKey("show_weather")
        val THRESHOLD = floatPreferencesKey("detection_threshold")
        val DISTANCE_UNIT = stringPreferencesKey("distance_unit")
        val ONLY_FAVORITES = booleanPreferencesKey("only_show_favorites")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
        val LANGUAGE = stringPreferencesKey("language")
    }

    val preferences: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            showWeather = prefs[Keys.SHOW_WEATHER] ?: true,
            detectionThresholdDegrees = prefs[Keys.THRESHOLD] ?: 15f,
            distanceUnit = prefs[Keys.DISTANCE_UNIT]?.let { safeEnum(it, DistanceUnit.entries) }
                ?: DistanceUnit.KILOMETERS,
            onlyShowFavorites = prefs[Keys.ONLY_FAVORITES] ?: false,
            themeMode = prefs[Keys.THEME_MODE]?.let { safeEnum(it, ThemeMode.entries) } ?: ThemeMode.SYSTEM,
            dynamicColor = prefs[Keys.DYNAMIC_COLOR] ?: true,
            language = prefs[Keys.LANGUAGE]?.let { tag -> AppLanguage.entries.firstOrNull { it.tag == tag } }
                ?: AppLanguage.ENGLISH
        )
    }

    suspend fun setShowWeather(value: Boolean) = context.dataStore.edit { it[Keys.SHOW_WEATHER] = value }
    suspend fun setThreshold(value: Float) = context.dataStore.edit { it[Keys.THRESHOLD] = value }
    suspend fun setDistanceUnit(value: DistanceUnit) = context.dataStore.edit { it[Keys.DISTANCE_UNIT] = value.name }
    suspend fun setOnlyShowFavorites(value: Boolean) = context.dataStore.edit { it[Keys.ONLY_FAVORITES] = value }
    suspend fun setThemeMode(value: ThemeMode) = context.dataStore.edit { it[Keys.THEME_MODE] = value.name }
    suspend fun setDynamicColor(value: Boolean) = context.dataStore.edit { it[Keys.DYNAMIC_COLOR] = value }
    suspend fun setLanguage(value: AppLanguage) = context.dataStore.edit { it[Keys.LANGUAGE] = value.tag }

    private fun <E : Enum<E>> safeEnum(name: String, values: List<E>): E? =
        values.firstOrNull { it.name == name }
}
