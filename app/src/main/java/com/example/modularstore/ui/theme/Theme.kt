package com.example.modularstore.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Enumeradores para personalizar independientemente el estilo.
 */
enum class AppThemeMode {
    BLUE,
    GREEN,
    PURPLE,
    PREMIUM
}

enum class AppBackgroundMode {
    LIGHT,
    DARK,
    PREMIUM
}

enum class AppTypographyMode {
    MODERN,
    CLASSIC
}

private val BlueColorScheme = lightColorScheme(
    primary = BluePrimary,
    onPrimary = BlueOnPrimary,
    primaryContainer = BluePrimaryContainer,
    secondary = BlueSecondary,
    background = BlueBackground,
    surface = BlueSurface,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F)
)

private val GreenColorScheme = lightColorScheme(
    primary = GreenPrimary,
    onPrimary = GreenOnPrimary,
    primaryContainer = GreenPrimaryContainer,
    secondary = GreenSecondary,
    background = GreenBackground,
    surface = GreenSurface,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F)
)

private val PurpleColorScheme = lightColorScheme(
    primary = PurplePrimary,
    onPrimary = PurpleOnPrimary,
    primaryContainer = PurplePrimaryContainer,
    secondary = PurpleSecondary,
    background = PurpleBackground,
    surface = PurpleSurface,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F)
)

private val PremiumColorScheme = darkColorScheme(
    primary = PremiumPrimary,
    onPrimary = PremiumOnPrimary,
    primaryContainer = PremiumPrimaryContainer,
    secondary = PremiumSecondary,
    background = PremiumBackground,
    surface = PremiumSurface,
    onPrimaryContainer = PremiumPrimary,
    onBackground = PremiumOnBackground,
    onSurface = PremiumOnSurface
)

@Composable
fun ModularStoreTheme(
    themeMode: AppThemeMode,
    backgroundMode: AppBackgroundMode = AppBackgroundMode.LIGHT,
    typographyMode: AppTypographyMode = AppTypographyMode.MODERN,
    content: @Composable () -> Unit
) {
    var colorScheme = when (themeMode) {
        AppThemeMode.BLUE -> BlueColorScheme
        AppThemeMode.GREEN -> GreenColorScheme
        AppThemeMode.PURPLE -> PurpleColorScheme
        AppThemeMode.PREMIUM -> PremiumColorScheme
    }

    // Apply independent background customization
    val customBackgroundColor = when (backgroundMode) {
        AppBackgroundMode.LIGHT -> Color(0xFFF8F9FA)
        AppBackgroundMode.DARK -> Color(0xFF121212)
        AppBackgroundMode.PREMIUM -> PremiumBackground
    }
    
    val customSurfaceColor = when (backgroundMode) {
        AppBackgroundMode.LIGHT -> Color(0xFFFFFFFF)
        AppBackgroundMode.DARK -> Color(0xFF1E1E1E)
        AppBackgroundMode.PREMIUM -> PremiumSurface
    }
    
    val customOnBackgroundColor = when (backgroundMode) {
        AppBackgroundMode.LIGHT -> Color(0xFF1C1B1F)
        AppBackgroundMode.DARK -> Color(0xFFE0E0E0)
        AppBackgroundMode.PREMIUM -> PremiumOnBackground
    }

    colorScheme = colorScheme.copy(
        background = customBackgroundColor,
        surface = customSurfaceColor,
        onBackground = customOnBackgroundColor,
        onSurface = customOnBackgroundColor
    )

    val typography = when (typographyMode) {
        AppTypographyMode.CLASSIC -> PremiumTypography
        AppTypographyMode.MODERN -> StandardTypography
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        shapes = Shapes,
        content = content
    )
}
