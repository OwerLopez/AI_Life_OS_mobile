package com.ailifeos.domain.model

enum class ThemeMode { SYSTEM, LIGHT, DARK }

/** User-controlled appearance preferences, persisted via DataStore. */
data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val dynamicColor: Boolean = true,
)
