package com.example.techeventapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import kotlinx.coroutines.flow.StateFlow

private val DarkColorScheme = darkColorScheme(
    primary = MD_Dark_Primary,
    background = MD_Dark_Background,
    surface = MD_Dark_Surface,
    onBackground = MD_Dark_TextPrimary,
    onSurface = MD_Dark_TextPrimary
)

private val LightColorScheme = lightColorScheme(
    primary = MD_Light_Primary,
    background = MD_Light_Background,
    surface = MD_Light_Surface,
    onBackground = MD_Light_TextPrimary,
    onSurface = MD_Light_TextPrimary
)

@Composable
fun TechEventAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}