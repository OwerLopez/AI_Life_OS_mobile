package com.ailifeos.domain.usecase.auth

import com.ailifeos.domain.model.User
import com.ailifeos.domain.repository.AuthRepository
import javax.inject.Inject

class SignInUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(email: String, password: String): Result<User> {
        val normalizedEmail = email.trim()
        if (normalizedEmail.isEmpty() || password.isEmpty()) {
            return Result.failure(IllegalArgumentException("Ingresa tu correo y contraseña."))
        }
        return repository.signIn(normalizedEmail, password)
    }
}
