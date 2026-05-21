package ro.pub.cs.systems.eim.compassapp.ui.navigation

sealed class Screen(val route: String, val label: String) {
    data object Login : Screen("login", "Login")
    data object Compass : Screen("compass", "Compass")
    data object Favorites : Screen("favorites", "Favorites")
    data object Settings : Screen("settings", "Settings")
}
