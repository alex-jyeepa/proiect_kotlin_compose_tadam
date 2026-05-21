package ro.pub.cs.systems.eim.compassapp

import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ro.pub.cs.systems.eim.compassapp.data.local.AppLanguage
import ro.pub.cs.systems.eim.compassapp.data.local.PreferencesRepository
import ro.pub.cs.systems.eim.compassapp.data.local.ThemeMode
import ro.pub.cs.systems.eim.compassapp.ui.navigation.AppNavigation
import ro.pub.cs.systems.eim.compassapp.ui.theme.CompassAppTheme
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val prefsViewModel: AppPrefsViewModel = hiltViewModel()
            val appPrefs by prefsViewModel.prefs.collectAsStateWithLifecycle()

            CompassAppTheme(themeMode = appPrefs.themeMode, dynamicColor = appPrefs.dynamicColor) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LocalizedContent(appPrefs.language) {
                        AppNavigation()
                    }
                }
            }
        }
    }
}

@Composable
private fun LocalizedContent(
    language: AppLanguage,
    content: @Composable () -> Unit
) {
    val activity = LocalContext.current
    val baseConfiguration = LocalConfiguration.current

    val locale = remember(language) { Locale.forLanguageTag(language.tag) }

    val localizedConfiguration = remember(baseConfiguration, locale) {
        Configuration(baseConfiguration).apply {
            setLocale(locale)
            setLocales(android.os.LocaleList(locale))
        }
    }

    remember(activity, locale) {
        Locale.setDefault(locale)
        @Suppress("DEPRECATION")
        activity.resources.updateConfiguration(
            localizedConfiguration,
            activity.resources.displayMetrics
        )
        Unit
    }

    CompositionLocalProvider(LocalConfiguration provides localizedConfiguration) {
        content()
    }
}

data class AppPrefsState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val dynamicColor: Boolean = true,
    val language: AppLanguage = AppLanguage.ENGLISH
)

@HiltViewModel
class AppPrefsViewModel @Inject constructor(
    prefs: PreferencesRepository
) : ViewModel() {
    val prefs: StateFlow<AppPrefsState> = prefs.preferences
        .map { AppPrefsState(it.themeMode, it.dynamicColor, it.language) }
        .stateIn(viewModelScope, SharingStarted.Eagerly, AppPrefsState())
}