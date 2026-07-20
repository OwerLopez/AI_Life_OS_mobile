package com.ailifeos.domain.repository

import com.ailifeos.domain.model.Task
import kotlinx.coroutines.flow.Flow

/** Contract for task persistence. Implemented in the data layer (offline-first). */
interface TaskRepository {

    fun observeTasks(userId: String): Flow<List<Task>>

    fun observeTask(taskId: String): Flow<Task?>

    suspend fun getById(taskId: String): Task?

    /** Tasks with a deadline within [fromMillis]..[toMillis] and still pending. */
    suspend fun getUpcomingPending(userId: String, fromMillis: Long, toMillis: Long): List<Task>

    suspend fun upsert(task: Task)

    suspend fun delete(taskId: String)

    suspend fun getUnsynced(userId: String): List<Task>

    suspend fun markSynced(ids: List<String>)
}
