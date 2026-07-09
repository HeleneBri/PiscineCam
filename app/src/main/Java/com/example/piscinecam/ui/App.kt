package com.example.piscinecam.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.piscinecam.ui.navigation.AppNavHost
import com.example.piscinecam.ui.theme.PiscineCamTheme

@Composable
fun App() {
    PiscineCamTheme {   // ⭐ IMPORTANT : applique ton thème ici
        val navController = rememberNavController()
        AppNavHost(navController)
    }
}
