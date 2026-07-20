package com.ailifeos.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ailifeos.domain.model.ThemeMode
import com.ailifeos.domain.model.UserPreferences
import com.ailifeos.domain.usecase.auth.ObserveAuthStateUseCase
import com.ailifeos.domain.usecase.preferences.ObservePreferencesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/** Auth session gate + theme resolution. */
sealed interface SessionState {
    data object Loading : SessionState
    data object Authenticated : SessionState
    data object Unauthenticated : SessionState
}

data class MainUiState(
    val session: SessionState = SessionState.Loading,
    val preferences: UserPreferences = UserPreferences(),
)

@HiltViewModel
class MainViewModel @Inject constructor(
    observeAuthState: ObserveAuthStateUseCase,
    observePreferences: ObservePreferencesUseCase,
) : ViewModel() {

    val uiState: StateFlow<MainUiState> =
        combine(
            observeAuthState().map { user ->
                if (user != null) SessionState.Authenticated else SessionState.Unauthenticated
            },
            observePreferences(),
        ) { session, prefs ->
            MainUiState(session = session, preferences = prefs)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MainUiState())
}

/** Resolves the effective dark-theme flag from the user's preference. */
fun UserPreferences.isDark(systemDark: Boolean): Boolean = when (themeMode) {
    ThemeMode.SYSTEM -> systemDark
    ThemeMode.LIGHT -> false
    ThemeMode.DARK -> true
}
