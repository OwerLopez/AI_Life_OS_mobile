package com.ailifeos.domain.usecase.task

import com.ailifeos.core.common.time.TimeProvider
import com.ailifeos.domain.model.Task
import com.ailifeos.domain.model.TaskPriority
import com.ailifeos.domain.model.TaskStatus
import com.ailifeos.domain.repository.TaskRepository
import java.util.UUID
import javax.inject.Inject

/** Creates or updates a task, enforcing a non-blank title and managing timestamps. */
class SaveTaskUseCase @Inject constructor(
    private val repository: TaskRepository,
    private val time: TimeProvider,
) {
    data class Params(
        val id: String? = null,
        val userId: String,
        val title: String,
        val description: String,
        val priority: TaskPriority,
        val deadline: Long?,
    )

    suspend operator fun invoke(params: Params): Result<Task> {
        val title = params.title.trim()
        if (title.isEmpty()) {
            return Result.failure(IllegalArgumentException("La tarea necesita un título."))
        }

        val now = time.now()
        val existing = params.id?.let { repository.getById(it) }

        val task = Task(
            id = params.id ?: UUID.randomUUID().toString(),
            userId = params.userId,
            title = title,
            description = params.description.trim(),
            priority = params.priority,
            status = existing?.status ?: TaskStatus.PENDING,
            deadline = params.deadline,
            createdAt = existing?.createdAt ?: now,
            updatedAt = now,
            isSynced = false,
        )
        repository.upsert(task)
        return Result.success(task)
    }
}
