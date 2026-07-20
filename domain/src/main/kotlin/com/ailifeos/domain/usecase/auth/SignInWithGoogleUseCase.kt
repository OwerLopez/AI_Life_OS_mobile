package com.ailifeos.domain.usecase.auth

import com.ailifeos.domain.model.User
import com.ailifeos.domain.repository.AuthRepository
import javax.inject.Inject

/** Completes Firebase sign-in from a Google ID token retrieved by the UI layer. */
class SignInWithGoogleUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(idToken: String): Result<User> {
        if (idToken.isBlank()) {
            return Result.failure(IllegalArgumentException("No se recibió un token de Google válido."))
        }
        return repository.signInWithGoogle(idToken)
    }
}
