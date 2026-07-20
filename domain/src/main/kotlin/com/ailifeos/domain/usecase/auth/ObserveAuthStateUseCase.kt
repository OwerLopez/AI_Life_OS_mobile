package com.ailifeos.domain.usecase.auth

import com.ailifeos.domain.model.User
import com.ailifeos.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Streams the authenticated user (or null) to drive session-based navigation. */
class ObserveAuthStateUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    operator fun invoke(): Flow<User?> = repository.authState
}
