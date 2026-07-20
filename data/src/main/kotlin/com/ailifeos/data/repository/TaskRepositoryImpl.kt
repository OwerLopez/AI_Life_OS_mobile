package com.ailifeos.data.repository

import com.ailifeos.core.common.dispatchers.IoDispatcher
import com.ailifeos.core.database.dao.TaskDao
import com.ailifeos.data.mapper.toDomain
import com.ailifeos.data.mapper.toEntity
import com.ailifeos.domain.model.Task
import com.ailifeos.domain.repository.TaskRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : TaskRepository {

    override fun observeTasks(userId: String): Flow<List<Task>> =
        taskDao.observeByUser(userId).map { list -> list.map { it.toDomain() } }

    override fun observeTask(taskId: String): Flow<Task?> =
        taskDao.observeById(taskId).map { it?.toDomain() }

    override suspend fun getById(taskId: String): Task? = withContext(ioDispatcher) {
        taskDao.getById(taskId)?.toDomain()
    }

    override suspend fun getUpcomingPending(
        userId: String,
        fromMillis: Long,
        toMillis: Long,
    ): List<Task> = withContext(ioDispatcher) {
        taskDao.getUpcomingPending(userId, fromMillis, toMillis).map { it.toDomain() }
    }

    override suspend fun upsert(task: Task) = withContext(ioDispatcher) {
        taskDao.upsert(task.toEntity())
    }

    override suspend fun delete(taskId: String) = withContext(ioDispatcher) {
        taskDao.deleteById(taskId)
    }

    override suspend fun getUnsynced(userId: String): List<Task> = withContext(ioDispatcher) {
        taskDao.getUnsynced(userId).map { it.toDomain() }
    }

    override suspend fun markSynced(ids: List<String>) = withContext(ioDispatcher) {
        if (ids.isNotEmpty()) taskDao.markSynced(ids)
    }
}
