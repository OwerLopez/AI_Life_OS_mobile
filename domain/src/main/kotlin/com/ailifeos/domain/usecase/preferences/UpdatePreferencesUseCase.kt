package com.ailifeos.domain.usecase.preferences

import com.ailifeos.domain.model.ThemeMode
import com.ailifeos.domain.repository.PreferencesRepository
import javax.inject.Inject

/** Groups the small appearance-preference mutations behind one injectable type. */
class UpdatePreferencesUseCase @Inject constructor(
    private val repository: PreferencesRepository,
) {
    suspend fun setThemeMode(mode: ThemeMode) = repository.setThemeMode(mode)
    suspend fun setDynamicColor(enabled: Boolean) = repository.setDynamicColor(enabled)
}
