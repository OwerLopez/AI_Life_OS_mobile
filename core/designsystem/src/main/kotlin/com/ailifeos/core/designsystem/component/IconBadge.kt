package com.ailifeos.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Flat, saturated color badge behind an icon — the "colorful dashboard" motif
 * used across quick-action cards, list rows and the profile menu. Each feature
 * gets one consistent [color] so the whole app reads as a coherent color system.
 */
@Composable
fun IconBadge(
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    iconSize: Dp = size / 2,
    circular: Boolean = true,
    contentDescription: String? = null,
) {
    val shape = if (circular) CircleShape else RoundedCornerShape(size / 3)
    Box(
        modifier
            .size(size)
            .clip(shape)
            .background(color.copy(alpha = 0.16f)),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = contentDescription, tint = color, modifier = Modifier.size(iconSize))
    }
}

/** Solid-fill variant (icon in white on a fully saturated color background). */
@Composable
fun SolidIconBadge(
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    iconSize: Dp = size / 2,
    circular: Boolean = true,
    contentDescription: String? = null,
) {
    val shape = if (circular) CircleShape else RoundedCornerShape(size / 3.2f)
    Box(
        modifier.size(size).clip(shape).background(color),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = contentDescription, tint = Color.White, modifier = Modifier.size(iconSize))
    }
}
