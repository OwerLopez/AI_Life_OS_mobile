package com.ailifeos.core.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/** Central place for the app's signature gradients so every surface stays coherent. */
object AiLifeGradients {

    /** The primary brand gradient (purple → blue), used for hero headers and CTAs. */
    val brand: Brush
        get() = Brush.linearGradient(listOf(GradientPurple, GradientBlue))

    /** A softer diagonal used behind auth and empty states. */
    val aurora: Brush
        get() = Brush.linearGradient(listOf(GradientPink, GradientPurple, GradientBlue))

    val cool: Brush
        get() = Brush.linearGradient(listOf(GradientBlue, GradientCyan))

    /** A subtle vertical scrim so text stays legible over gradients. */
    fun scrim(color: Color): Brush =
        Brush.verticalGradient(listOf(Color.Transparent, color.copy(alpha = 0.35f)))
}

/** A translucent gradient tuned for glassmorphism surfaces in the current theme. */
@Composable
fun glassGradient(): Brush = Brush.linearGradient(
    listOf(
        Color.White.copy(alpha = 0.18f),
        Color.White.copy(alpha = 0.04f),
    ),
)
