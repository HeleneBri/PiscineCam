package com.example.piscinecam.ui.navigation

sealed class Screen(val route: String) {

    object Home : Screen("home")

    object AddCamera : Screen("addcamera")

    // 🔥 La route qui manquait !
    object Cameras : Screen("cameras")

    object Player : Screen("player/{url}") {
        fun createRoute(url: String) = "player/$url"
    }

    object Settings : Screen("settings")
}
