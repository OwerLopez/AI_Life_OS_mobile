package com.ailifeos.core.designsystem.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.ailifeos.core.designsystem.theme.AiLifeGradients

/**
 * The app's bottom navigation: a floating translucent glass bar so the active
 * screen's gradient shows through, with a gradient badge marking the selected
 * tab (instead of Material's default solid pill indicator).
 */
@Composable
fun GlassBottomBar(
    items: List<BottomBarItem>,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .navigationBarsPadding()
                .softShadow(radius = 14.dp, corner = 26.dp)
                .glass(corner = 26.dp, alpha = 0.75f)
                .height(68.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            items.forEach { item ->
                BottomBarTab(item, Modifier.weight(1f))
            }
        }
    }
}

data class BottomBarItem(
    val icon: ImageVector,
    val label: String,
    val selected: Boolean,
    val onClick: () -> Unit,
)

@Composable
private fun BottomBarTab(item: BottomBarItem, modifier: Modifier = Modifier) {
    val interaction = remember { MutableInteractionSource() }
    val scale by animateFloatAsState(if (item.selected) 1f else 0.94f, label = "tabScale")

    Column(
        modifier = modifier
            .scale(scale)
            .clickable(
                interactionSource = interaction,
                indication = null,
                onClick = item.onClick,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        if (item.selected) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(AiLifeGradients.brand),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    item.icon,
                    contentDescription = item.label,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp),
                )
            }
        } else {
            Icon(
                item.icon,
                contentDescription = item.label,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Text(
            item.label,
            style = MaterialTheme.typography.labelMedium,
            color = if (item.selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
