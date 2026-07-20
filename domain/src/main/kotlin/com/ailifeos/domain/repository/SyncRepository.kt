package com.ailifeos.domain.repository

/** Backs up locally-created/edited notes and tasks to the cloud (offline-first). */
interface SyncRepository {

    /** Pushes all unsynced items for [userId] to the backend; returns how many synced. */
    suspend fun pushUnsynced(userId: String): Result<Int>
}
