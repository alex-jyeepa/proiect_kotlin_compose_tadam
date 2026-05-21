package ro.pub.cs.systems.eim.compassapp.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ro.pub.cs.systems.eim.compassapp.data.firebase.AuthRepository
import ro.pub.cs.systems.eim.compassapp.data.local.AppLanguage
import ro.pub.cs.systems.eim.compassapp.data.local.PreferencesRepository
import ro.pub.cs.systems.eim.compassapp.data.local.SecureStorage
import ro.pub.cs.systems.eim.compassapp.data.local.ThemeMode
import ro.pub.cs.systems.eim.compassapp.data.local.UserPreferences
import ro.pub.cs.systems.eim.compassapp.data.model.DistanceUnit
import javax.inject.Inject

data class SettingsUiState(
    val prefs: UserPreferences = UserPreferences(),
    val email: String? = null
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val prefsRepo: PreferencesRepository,
    private val auth: AuthRepository,
    private val secureStorage: SecureStorage
) : ViewModel() {

    val state: StateFlow<SettingsUiState> = combine(
        prefsRepo.preferences,
        flowOf(auth.currentUser?.email)
    ) { p, email -> SettingsUiState(prefs = p, email = email) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), SettingsUiState())

    fun setShowWeather(v: Boolean) = viewModelScope.launch { prefsRepo.setShowWeather(v) }
    fun setThreshold(v: Float) = viewModelScope.launch { prefsRepo.setThreshold(v) }
    fun setDistanceUnit(v: DistanceUnit) = viewModelScope.launch { prefsRepo.setDistanceUnit(v) }
    fun setOnlyShowFavorites(v: Boolean) = viewModelScope.launch { prefsRepo.setOnlyShowFavorites(v) }
    fun setThemeMode(v: ThemeMode) = viewModelScope.launch { prefsRepo.setThemeMode(v) }
    fun setDynamicColor(v: Boolean) = viewModelScope.launch { prefsRepo.setDynamicColor(v) }

    fun setLanguage(v: AppLanguage) = viewModelScope.launch {
        prefsRepo.setLanguage(v)
    }

    fun signOut() {
        secureStorage.clear()
        auth.signOut()
    }
}
