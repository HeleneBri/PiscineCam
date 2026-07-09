package com.example.piscinecam.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

// 👉 IMPORTANT : importer AppNavGraph dans le BON package
import com.example.piscinecam.ui.navigation.AppNavGraph

@Composable
fun AppNavHost(navController: NavHostController) {
    AppNavGraph(navController)
}
