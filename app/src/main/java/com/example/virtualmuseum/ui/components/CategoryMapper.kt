package com.example.virtualmuseum.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Science
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.virtualmuseum.domain.model.ExhibitCategory
import com.example.virtualmuseum.theme.CategoryArt
import com.example.virtualmuseum.theme.CategoryHistory
import com.example.virtualmuseum.theme.CategoryScience
import com.example.virtualmuseum.theme.CategoryTechnology

/**
 * Función de extensión para obtener el ícono Material Design correspondiente a la categoría.
 */
val ExhibitCategory.iconVector: ImageVector
    get() = when (this) {
        ExhibitCategory.ART -> Icons.Default.Brush
        ExhibitCategory.TECHNOLOGY -> Icons.Default.Computer
        ExhibitCategory.HISTORY -> Icons.Default.HistoryEdu
        ExhibitCategory.SCIENCE -> Icons.Default.Science
    }

/**
 * Función que mapea categorías a colores de forma segura.
 */
fun getCategoryColor(category: ExhibitCategory): Color {
    return when (category) {
        ExhibitCategory.ART -> CategoryArt
        ExhibitCategory.TECHNOLOGY -> CategoryTechnology
        ExhibitCategory.HISTORY -> CategoryHistory
        ExhibitCategory.SCIENCE -> CategoryScience
    }
}
