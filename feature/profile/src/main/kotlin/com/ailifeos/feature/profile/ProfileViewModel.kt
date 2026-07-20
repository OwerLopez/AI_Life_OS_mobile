package com.ailifeos.feature.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ailifeos.domain.model.User
import com.ailifeos.domain.usecase.auth.GetCurrentUserIdUseCase
import com.ailifeos.domain.usecase.auth.ObserveAuthStateUseCase
import com.ailifeos.domain.usecase.auth.SignOutUseCase
import com.ailifeos.domain.usecase.sync.SyncUserDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileUiState(
    val isSyncing: Boolean = false,
    val syncMessage: String? = null,
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    observeAuthState: ObserveAuthStateUseCase,
    private val signOutUseCase: SignOutUseCase,
    private val syncUserData: SyncUserDataUseCase,
    private val getCurrentUserId: GetCurrentUserIdUseCase,
) : ViewModel() {

    val user: StateFlow<User?> =
        observeAuthState().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun signOut() {
        viewModelScope.launch { signOutUseCase() }
    }

    fun syncNow() {
        val userId = getCurrentUserId() ?: return
        if (_uiState.value.isSyncing) return
        _uiState.update { it.copy(isSyncing = true, syncMessage = null) }
        viewModelScope.launch {
            val result = syncUserData(userId)
            _uiState.update {
                it.copy(
                    isSyncing = false,
                    syncMessage = result.fold(
                        onSuccess = { count -> if (count > 0) "$count elemento(s) sincronizados" else "Todo está al día" },
                        onFailure = { "No se pudo sincronizar. Verifica tu conexión." },
                    ),
                )
            }
        }
    }
}
