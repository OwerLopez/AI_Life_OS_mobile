package com.ailifeos.core.designsystem.theme

import androidx.compose.ui.graphics.Color

/**
 * Deterministically maps a free-form string (a note's category, a task's title…)
 * to one of the flat accent colors, so the same category always reads the same
 * color across the app without needing to persist a color choice.
 */
object NoteAccentPalette {
    private val colors = listOf(
        AccentBlue, AccentPurple, AccentPink, AccentOrange, AccentGreen, AccentTeal, AccentIndigo, AccentAmber,
    )

    fun forKey(key: String): Color {
        val index = if (key.isBlank()) 0 else key.trim().lowercase().hashCode().let { (it and Int.MAX_VALUE) % colors.size }
        return colors[index]
    }
}
