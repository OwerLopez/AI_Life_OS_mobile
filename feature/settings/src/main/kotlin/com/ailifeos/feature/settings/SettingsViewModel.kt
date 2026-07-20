package com.ailifeos.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ailifeos.domain.model.ThemeMode
import com.ailifeos.domain.model.UserPreferences
import com.ailifeos.domain.usecase.preferences.ObservePreferencesUseCase
import com.ailifeos.domain.usecase.preferences.UpdatePreferencesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    observePreferences: ObservePreferencesUseCase,
    private val updatePreferences: UpdatePreferencesUseCase,
) : ViewModel() {

    val preferences: StateFlow<UserPreferences> =
        observePreferences().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            UserPreferences(),
        )

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { updatePreferences.setThemeMode(mode) }
    }

    fun setDynamicColor(enabled: Boolean) {
        viewModelScope.launch { updatePreferences.setDynamicColor(enabled) }
    }
}
