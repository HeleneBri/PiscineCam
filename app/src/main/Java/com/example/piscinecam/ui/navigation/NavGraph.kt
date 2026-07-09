package com.example.piscinecam.ui.navigation

import android.net.Uri
import androidx.annotation.OptIn
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.piscinecam.ui.addcamera.AddCameraScreen
import com.example.piscinecam.ui.cameras.MesCamerasScreen
import com.example.piscinecam.ui.home.HomeScreen
import com.example.piscinecam.ui.settings.SettingsScreen
import com.example.piscinecam.ui.player.PlayerScreen
import androidx.media3.common.util.UnstableApi

@OptIn(UnstableApi::class)
@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("add_camera") {
            AddCameraScreen(navController)
        }

        composable("mes_cameras") {
            MesCamerasScreen(navController)
        }

        composable("settings") {
            SettingsScreen(navController)
        }

        // ✔ ROUTE CORRIGÉE : cameraUrl
        composable("player/{cameraUrl}") { backStackEntry ->

            val url = Uri.decode(backStackEntry.arguments?.getString("cameraUrl") ?: "")

            // ✔ APPEL CORRIGÉ : cameraUrl
            PlayerScreen(
                navController = navController,
                cameraUrl = url
            )
        }
    }
}
