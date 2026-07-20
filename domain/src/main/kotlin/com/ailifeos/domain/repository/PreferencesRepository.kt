package com.ailifeos.domain.repository

import com.ailifeos.domain.model.ThemeMode
import com.ailifeos.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow

/** Persists user appearance preferences. Backed by DataStore in the data layer. */
interface PreferencesRepository {
    val preferences: Flow<UserPreferences>
    suspend fun setThemeMode(mode: ThemeMode)
    suspend fun setDynamicColor(enabled: Boolean)
}
