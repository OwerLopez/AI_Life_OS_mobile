package com.ailifeos.domain.usecase.sync

import com.ailifeos.domain.repository.SyncRepository
import javax.inject.Inject

/** Pushes pending local changes to the cloud; returns the number of items synced. */
class SyncUserDataUseCase @Inject constructor(
    private val repository: SyncRepository,
) {
    suspend operator fun invoke(userId: String): Result<Int> = repository.pushUnsynced(userId)
}
