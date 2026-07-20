package com.example.modularstore.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Headset
import androidx.compose.material.icons.filled.Mouse
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.modularstore.data.CategoryInfo

/**
 * Componente obligatorio CategoryCard.
 * Muestra el nombre de la categoría, la cantidad de productos vinculados,
 * un ícono representativo dinámico y un botón reusable para filtrar.
 */
@Composable
fun CategoryCard(
    category: CategoryInfo,
    onCategoryClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val icon = when (category.iconType) {
        "ic_computer" -> Icons.Default.Computer
        "ic_mouse" -> Icons.Default.Mouse
        "ic_headset" -> Icons.Default.Headset
        else -> Icons.Default.Devices
    }

    Card(
        modifier = modifier
            .width(180.dp)
            .padding(8.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = category.name,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .size(40.dp)
                    .padding(bottom = 6.dp)
            )

            Text(
                text = category.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "${category.count} artículos",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            AppButton(
                text = "Explorar",
                onClick = { onCategoryClick(category.name) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
