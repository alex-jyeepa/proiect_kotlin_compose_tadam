package ro.pub.cs.systems.eim.compassapp.ui.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ro.pub.cs.systems.eim.compassapp.R
import ro.pub.cs.systems.eim.compassapp.data.local.AppLanguage
import ro.pub.cs.systems.eim.compassapp.data.local.ThemeMode
import ro.pub.cs.systems.eim.compassapp.data.model.DistanceUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
    onSignedOut: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.settings_title)) }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            state.email?.let {
                Text(stringResource(R.string.settings_signed_in_as), style = MaterialTheme.typography.labelMedium)
                Text(it, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(16.dp))
            }

            SectionHeader(stringResource(R.string.compass_point_at_city))
            ToggleRow(
                title = stringResource(R.string.settings_show_weather),
                description = stringResource(R.string.settings_show_weather_desc),
                checked = state.prefs.showWeather,
                onChange = viewModel::setShowWeather
            )
            Divider(Modifier.padding(vertical = 8.dp))
            ToggleRow(
                title = stringResource(R.string.settings_only_favorites),
                description = stringResource(R.string.settings_only_favorites_desc),
                checked = state.prefs.onlyShowFavorites,
                onChange = viewModel::setOnlyShowFavorites
            )

            Divider(Modifier.padding(vertical = 8.dp))
            Text("${stringResource(R.string.settings_threshold)}: ${state.prefs.detectionThresholdDegrees.toInt()}°")
            Slider(
                value = state.prefs.detectionThresholdDegrees,
                onValueChange = viewModel::setThreshold,
                valueRange = 5f..30f,
                steps = 24
            )
            Text(
                stringResource(R.string.settings_threshold_desc),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Divider(Modifier.padding(vertical = 8.dp))
            SectionHeader(stringResource(R.string.settings_distance_unit))
            RadioRow(
                selected = state.prefs.distanceUnit == DistanceUnit.KILOMETERS,
                label = stringResource(R.string.settings_km),
                onClick = { viewModel.setDistanceUnit(DistanceUnit.KILOMETERS) }
            )
            RadioRow(
                selected = state.prefs.distanceUnit == DistanceUnit.MILES,
                label = stringResource(R.string.settings_mi),
                onClick = { viewModel.setDistanceUnit(DistanceUnit.MILES) }
            )

            Divider(Modifier.padding(vertical = 8.dp))
            SectionHeader(stringResource(R.string.settings_theme))
            RadioRow(state.prefs.themeMode == ThemeMode.SYSTEM, stringResource(R.string.settings_theme_system)) {
                viewModel.setThemeMode(ThemeMode.SYSTEM)
            }
            RadioRow(state.prefs.themeMode == ThemeMode.LIGHT, stringResource(R.string.settings_theme_light)) {
                viewModel.setThemeMode(ThemeMode.LIGHT)
            }
            RadioRow(state.prefs.themeMode == ThemeMode.DARK, stringResource(R.string.settings_theme_dark)) {
                viewModel.setThemeMode(ThemeMode.DARK)
            }
            Spacer(Modifier.height(4.dp))
            ToggleRow(
                title = stringResource(R.string.settings_dynamic_color),
                description = stringResource(R.string.settings_dynamic_color_desc),
                checked = state.prefs.dynamicColor,
                onChange = viewModel::setDynamicColor
            )

            Divider(Modifier.padding(vertical = 8.dp))
            SectionHeader(stringResource(R.string.settings_language))
            RadioRow(state.prefs.language == AppLanguage.ENGLISH, stringResource(R.string.settings_language_en)) {
                viewModel.setLanguage(AppLanguage.ENGLISH)
            }
            RadioRow(state.prefs.language == AppLanguage.ROMANIAN, stringResource(R.string.settings_language_ro)) {
                viewModel.setLanguage(AppLanguage.ROMANIAN)
            }

            Spacer(Modifier.height(24.dp))
            Button(
                onClick = { viewModel.signOut(); onSignedOut() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) { Text(stringResource(R.string.settings_sign_out)) }
        }
    }
}

@Composable
private fun SectionHeader(text: String) {
    Text(text, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(bottom = 4.dp))
}

@Composable
private fun ToggleRow(title: String, description: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
private fun RadioRow(selected: Boolean, label: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Spacer(Modifier.width(8.dp))
        Text(label)
    }
}
