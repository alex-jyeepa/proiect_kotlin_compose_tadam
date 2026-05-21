package ro.pub.cs.systems.eim.compassapp.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import ro.pub.cs.systems.eim.compassapp.R
import ro.pub.cs.systems.eim.compassapp.ui.screens.compass.CompassScreen
import ro.pub.cs.systems.eim.compassapp.ui.screens.favorites.FavoritesScreen
import ro.pub.cs.systems.eim.compassapp.ui.screens.login.LoginScreen
import ro.pub.cs.systems.eim.compassapp.ui.screens.settings.SettingsScreen

@Composable
fun AppNavigation(rootViewModel: RootViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val authState by rootViewModel.isLoggedIn.collectAsStateWithLifecycle()

    val current = navController.currentBackStackEntryAsState().value?.destination
    val showBottomBar = authState == true && current?.route in listOf(
        Screen.Compass.route, Screen.Favorites.route, Screen.Settings.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    listOf(
                        Triple(Screen.Compass, Icons.Default.Explore, R.string.nav_compass),
                        Triple(Screen.Favorites, Icons.Default.Star, R.string.nav_favorites),
                        Triple(Screen.Settings, Icons.Default.Settings, R.string.nav_settings)
                    ).forEach { (screen, icon, labelRes) ->
                        val selected = current?.hierarchy?.any { it.route == screen.route } == true
                        val label = stringResource(labelRes)
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(Screen.Compass.route) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        val start = when (authState) {
            true -> Screen.Compass.route
            false -> Screen.Login.route
            null -> Screen.Login.route
        }
        NavHost(
            navController = navController,
            startDestination = start,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoggedIn = {
                        navController.navigate(Screen.Compass.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Compass.route) { CompassScreen() }
            composable(Screen.Favorites.route) { FavoritesScreen() }
            composable(Screen.Settings.route) {
                SettingsScreen(onSignedOut = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Compass.route) { inclusive = true }
                    }
                })
            }
        }
    }
}
