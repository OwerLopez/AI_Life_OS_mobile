package com.ailifeos.domain.usecase.task

import com.ailifeos.core.common.time.TimeProvider
import com.ailifeos.domain.model.TaskStatus
import com.ailifeos.domain.repository.TaskRepository
import javax.inject.Inject

/** Flips a task between PENDING and COMPLETED and bumps its updated timestamp. */
class ToggleTaskStatusUseCase @Inject constructor(
    private val repository: TaskRepository,
    private val time: TimeProvider,
) {
    suspend operator fun invoke(taskId: String) {
        val task = repository.getById(taskId) ?: return
        val newStatus =
            if (task.status == TaskStatus.PENDING) TaskStatus.COMPLETED else TaskStatus.PENDING
        repository.upsert(
            task.copy(status = newStatus, updatedAt = time.now(), isSynced = false),
        )
    }
}
