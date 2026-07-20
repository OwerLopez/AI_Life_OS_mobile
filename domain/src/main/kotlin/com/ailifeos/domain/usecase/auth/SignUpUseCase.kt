package com.ailifeos.domain.usecase.auth

import com.ailifeos.domain.model.User
import com.ailifeos.domain.repository.AuthRepository
import javax.inject.Inject

class SignUpUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(
        email: String,
        password: String,
        displayName: String,
    ): Result<User> {
        val normalizedEmail = email.trim()
        val name = displayName.trim()
        if (name.isEmpty()) {
            return Result.failure(IllegalArgumentException("Ingresa tu nombre."))
        }
        if (!normalizedEmail.contains('@')) {
            return Result.failure(IllegalArgumentException("Ingresa un correo válido."))
        }
        if (password.length < MIN_PASSWORD_LENGTH) {
            return Result.failure(
                IllegalArgumentException("La contraseña debe tener al menos $MIN_PASSWORD_LENGTH caracteres."),
            )
        }
        return repository.signUp(normalizedEmail, password, name)
    }

    private companion object {
        const val MIN_PASSWORD_LENGTH = 6
    }
}
