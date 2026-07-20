package com.ailifeos.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ailifeos.core.designsystem.theme.glassGradient

/** Soft, diffuse elevation shadow used by premium cards. */
fun Modifier.softShadow(
    radius: Dp = 20.dp,
    corner: Dp = 24.dp,
    color: Color = Color.Black.copy(alpha = 0.12f),
): Modifier = this.shadow(
    elevation = radius,
    shape = RoundedCornerShape(corner),
    ambientColor = color,
    spotColor = color,
)

/**
 * Glassmorphism surface: a translucent, subtly-bordered panel with a light
 * gradient sheen. Cross-version safe (does not rely on backdrop blur).
 */
@Composable
fun Modifier.glass(
    corner: Dp = 24.dp,
    alpha: Float = 0.55f,
    gradient: Brush = glassGradient(),
): Modifier {
    val shape = RoundedCornerShape(corner)
    return this
        .clip(shape)
        .background(MaterialTheme.colorScheme.surface.copy(alpha = alpha))
        .background(gradient)
        .border(
            width = 1.dp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f),
            shape = shape,
        )
}
