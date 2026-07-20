package com.example.virtualmuseum.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

/**
 * Modos de tema disponibles para la aplicación del museo.
 * Cada modo define una paleta de colores distinta.
 */
enum class MuseumThemeMode(val displayName: String) {
    CLASSIC("Museum Classic"),
    DARK("Museum Dark"),
    MODERN("Museum Modern")
}

private val ClassicColorScheme = lightColorScheme(
    primary = ClassicPrimary,
    onPrimary = ClassicOnPrimary,
    primaryContainer = ClassicPrimaryContainer,
    secondary = ClassicSecondary,
    background = ClassicBackground,
    surface = ClassicSurface,
    onBackground = ClassicOnBackground,
    onSurface = ClassicOnSurface,
    surfaceVariant = ClassicSurfaceVariant,
    tertiary = ClassicTertiary
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    secondary = DarkSecondary,
    background = DarkBackground,
    surface = DarkSurface,
    onBackground = DarkOnBackground,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    tertiary = DarkTertiary
)

private val ModernColorScheme = lightColorScheme(
    primary = ModernPrimary,
    onPrimary = ModernOnPrimary,
    primaryContainer = ModernPrimaryContainer,
    secondary = ModernSecondary,
    background = ModernBackground,
    surface = ModernSurface,
    onBackground = ModernOnBackground,
    onSurface = ModernOnSurface,
    surfaceVariant = ModernSurfaceVariant,
    tertiary = ModernTertiary
)

/**
 * Tema principal de la aplicación Virtual Museum.
 * Acepta un MuseumThemeMode y aplica la paleta de colores, tipografía y formas correspondientes.
 */
@Composable
fun VirtualMuseumTheme(
    themeMode: MuseumThemeMode = MuseumThemeMode.CLASSIC,
    content: @Composable () -> Unit
) {
    val colorScheme = when (themeMode) {
        MuseumThemeMode.CLASSIC -> ClassicColorScheme
        MuseumThemeMode.DARK -> DarkColorScheme
        MuseumThemeMode.MODERN -> ModernColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MuseumTypography,
        shapes = MuseumShapes,
        content = content
    )
}
