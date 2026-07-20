package com.ailifeos.feature.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ailifeos.domain.usecase.auth.SignInUseCase
import com.ailifeos.domain.usecase.auth.SignInWithGoogleUseCase
import com.ailifeos.domain.usecase.auth.SignUpUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val email: String = "",
    val password: String = "",
    val displayName: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val signIn: SignInUseCase,
    private val signUp: SignUpUseCase,
    private val signInWithGoogle: SignInWithGoogleUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(AuthUiState())
    val state: StateFlow<AuthUiState> = _state.asStateFlow()

    fun onEmailChange(value: String) = _state.update { it.copy(email = value, errorMessage = null) }
    fun onPasswordChange(value: String) = _state.update { it.copy(password = value, errorMessage = null) }
    fun onNameChange(value: String) = _state.update { it.copy(displayName = value, errorMessage = null) }

    /** On success the Firebase auth-state change drives navigation at the app root. */
    fun signIn() = submit { signIn(it.email, it.password) }

    fun signUp() = submit { signUp(it.email, it.password, it.displayName) }

    /** Called by the screen after the Google account picker returns an ID token. */
    fun onGoogleIdToken(idToken: String) {
        _state.update { it.copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch {
            signInWithGoogle(idToken).onFailure { error ->
                _state.update { it.copy(isLoading = false, errorMessage = error.message ?: "No se pudo continuar con Google.") }
            }
        }
    }

    /** Called by the screen when the account picker fails or is cancelled. */
    fun onGoogleError(message: String?) {
        _state.update { it.copy(isLoading = false, errorMessage = message) }
    }

    fun setGoogleLoading() = _state.update { it.copy(isLoading = true, errorMessage = null) }

    private fun submit(action: suspend (AuthUiState) -> Result<*>) {
        val current = _state.value
        if (current.isLoading) return
        _state.update { it.copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch {
            val result = action(current)
            result.onFailure { error ->
                _state.update {
                    it.copy(isLoading = false, errorMessage = error.message ?: "Algo salió mal.")
                }
            }
            // On success we keep isLoading true; the root observer swaps to the main graph.
        }
    }
}
