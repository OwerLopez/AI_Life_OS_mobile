package com.ailifeos.core.designsystem.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ailifeos.core.designsystem.theme.AiLifeGradients

/**
 * A premium glassmorphism card with a soft shadow and an optional press-scale
 * microinteraction when [onClick] is provided.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.97f else 1f, label = "cardScale")

    val base = modifier
        .scale(scale)
        .softShadow()
        .glass()
    val clickable = if (onClick != null) {
        base.clickable(interactionSource = interaction, indication = null, onClick = onClick)
    } else {
        base
    }
    Box(clickable.padding(1.dp)) { content() }
}

/** Full-screen background with a subtle brand-tinted radial wash behind content. */
@Composable
fun GradientBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val wash = Brush.verticalGradient(
        listOf(
            scheme.primary.copy(alpha = 0.10f),
            scheme.background,
            scheme.tertiary.copy(alpha = 0.06f),
        ),
    )
    Box(modifier.fillMaxSize().background(scheme.background).background(wash)) {
        content()
    }
}

/** A tall rounded hero header painted with the signature brand gradient. */
@Composable
fun GradientHeroHeader(
    modifier: Modifier = Modifier,
    gradient: Brush = AiLifeGradients.brand,
    content: @Composable () -> Unit,
) {
    Box(
        modifier
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(gradient),
    ) {
        Box(Modifier.background(AiLifeGradients.scrim(Color.Black))) { content() }
    }
}
