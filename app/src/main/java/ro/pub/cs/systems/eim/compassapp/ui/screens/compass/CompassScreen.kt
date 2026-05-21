package ro.pub.cs.systems.eim.compassapp.ui.screens.compass

import android.Manifest
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import ro.pub.cs.systems.eim.compassapp.R
import ro.pub.cs.systems.eim.compassapp.data.model.Direction
import ro.pub.cs.systems.eim.compassapp.data.model.WeatherCondition

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CompassScreen(viewModel: CompassViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val permission = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION) { granted ->
        if (granted) viewModel.onLocationPermissionGranted()
    }
    LaunchedEffect(Unit) {
        if (!permission.status.isGranted) permission.launchPermissionRequest()
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = state.compass.direction?.let { stringResource(it.labelRes()) }
                ?: stringResource(R.string.direction_unknown),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text("${state.compass.azimuthDegrees.toInt()}°", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        CompassDial(azimuth = state.compass.azimuthDegrees, modifier = Modifier.size(280.dp))

        Spacer(Modifier.height(16.dp))

        if (!permission.status.isGranted) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(stringResource(R.string.compass_location_permission_needed))
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { permission.launchPermissionRequest() }) {
                        Text(stringResource(R.string.compass_grant_permission))
                    }
                }
            }
        } else if (state.location == null) {
            Text(stringResource(R.string.compass_getting_location), color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else if (state.detected.isEmpty()) {
            Text(stringResource(R.string.compass_point_at_city), color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else {
            state.detected.forEach { detected ->
                DetectedCityCard(
                    detected = detected,
                    weather = state.weather[detected.city.name],
                    distanceUnit = state.prefs.distanceUnit,
                    showWeather = state.prefs.showWeather
                )
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun CompassDial(azimuth: Float, modifier: Modifier = Modifier) {
    var lastAzimuth by remember { mutableFloatStateOf(azimuth) }
    var unwrappedTarget by remember { mutableFloatStateOf(-azimuth) }
    LaunchedEffect(azimuth) {
        val delta = ((azimuth - lastAzimuth + 540f) % 360f) - 180f
        unwrappedTarget -= delta
        lastAzimuth = azimuth
    }

    val rotation by animateFloatAsState(
        targetValue = unwrappedTarget,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "compass_rotation"
    )
    val colorScheme = MaterialTheme.colorScheme
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val radius = size.minDimension / 2f
            val center = Offset(size.width / 2f, size.height / 2f)
            drawCircle(color = colorScheme.outline, radius = radius, style = Stroke(width = 4f))
            rotate(rotation) {
                for (i in 0 until 360 step 15) {
                    val isCardinal = i % 90 == 0
                    val tickLen = if (isCardinal) 24f else 12f
                    rotate(i.toFloat()) {
                        drawLine(
                            color = colorScheme.onSurface,
                            start = Offset(center.x, center.y - radius),
                            end = Offset(center.x, center.y - radius + tickLen),
                            strokeWidth = if (isCardinal) 5f else 2f
                        )
                    }
                }
                // Cardinal labels
                drawContext.canvas.nativeCanvas.apply {
                    val paint = android.graphics.Paint().apply {
                        color = android.graphics.Color.argb(255, 255, 255, 255)
                        textSize = 40f
                        textAlign = android.graphics.Paint.Align.CENTER
                        isAntiAlias = true
                        isFakeBoldText = true
                    }
                    drawText("N", center.x, center.y - radius + 56f, paint.apply {
                        color = android.graphics.Color.RED
                    })
                    paint.color = android.graphics.Color.WHITE
                    drawText("E", center.x + radius - 56f, center.y + 14f, paint)
                    drawText("S", center.x, center.y + radius - 36f, paint)
                    drawText("W", center.x - radius + 56f, center.y + 14f, paint)
                }
            }
            drawLine(
                color = colorScheme.primary,
                start = Offset(center.x, center.y - radius - 10f),
                end = Offset(center.x, center.y - radius + 30f),
                strokeWidth = 8f
            )
        }
    }
}

@Composable
private fun DetectedCityCard(
    detected: DetectedCity,
    weather: ro.pub.cs.systems.eim.compassapp.data.model.Weather?,
    distanceUnit: ro.pub.cs.systems.eim.compassapp.data.model.DistanceUnit,
    showWeather: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (detected.isFavorite) "★ ${detected.city.name}" else detected.city.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(distanceUnit.format(detected.distanceMeters), color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (showWeather) {
                Spacer(Modifier.height(6.dp))
                if (weather == null) {
                    Text(stringResource(R.string.compass_loading_weather), style = MaterialTheme.typography.bodySmall)
                } else {
                    Text(
                        text = stringResource(
                            R.string.weather_row_format,
                            weather.temperature,
                            stringResource(weather.condition.labelRes()),
                            weather.humidity,
                            weather.windSpeed
                        ),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

private fun Direction.labelRes(): Int = when (this) {
    Direction.NORTH -> R.string.direction_north
    Direction.NORTHEAST -> R.string.direction_northeast
    Direction.EAST -> R.string.direction_east
    Direction.SOUTHEAST -> R.string.direction_southeast
    Direction.SOUTH -> R.string.direction_south
    Direction.SOUTHWEST -> R.string.direction_southwest
    Direction.WEST -> R.string.direction_west
    Direction.NORTHWEST -> R.string.direction_northwest
}

private fun WeatherCondition.labelRes(): Int = when (this) {
    WeatherCondition.CLEAR -> R.string.weather_clear
    WeatherCondition.PARTLY_CLOUDY -> R.string.weather_partly_cloudy
    WeatherCondition.FOGGY -> R.string.weather_foggy
    WeatherCondition.DRIZZLE -> R.string.weather_drizzle
    WeatherCondition.RAIN -> R.string.weather_rain
    WeatherCondition.SNOW -> R.string.weather_snow
    WeatherCondition.RAIN_SHOWERS -> R.string.weather_rain_showers
    WeatherCondition.SNOW_SHOWERS -> R.string.weather_snow_showers
    WeatherCondition.THUNDERSTORM -> R.string.weather_thunderstorm
    WeatherCondition.UNKNOWN -> R.string.weather_unknown
}
