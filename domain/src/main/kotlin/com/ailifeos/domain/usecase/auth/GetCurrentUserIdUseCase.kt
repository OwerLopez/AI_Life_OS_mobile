package com.ailifeos.domain.usecase.auth

import com.ailifeos.domain.repository.AuthRepository
import javax.inject.Inject

/** Returns the signed-in user id, or null when no session is active. */
class GetCurrentUserIdUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    operator fun invoke(): String? = repository.currentUserId()
}
