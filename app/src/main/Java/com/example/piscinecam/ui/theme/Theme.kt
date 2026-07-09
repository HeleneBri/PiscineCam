package com.example.piscinecam.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = md_theme_light_primary,        // Bleu PiscineCam
    onPrimary = md_theme_light_onPrimary,    // Texte blanc
    secondary = md_theme_light_secondary,    // Bleu PiscineCam
    onSecondary = md_theme_light_onSecondary,
    tertiary = PiscineBlueLight              // Bleu clair
)

@Composable
fun PiscineCamTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
