package com.ailifeos.domain.usecase.task

import com.ailifeos.core.common.time.TimeProvider
import com.ailifeos.domain.model.Task
import com.ailifeos.domain.repository.TaskRepository
import javax.inject.Inject

/** Pending tasks whose deadline falls within the next [windowMillis]. */
class GetUpcomingTasksUseCase @Inject constructor(
    private val repository: TaskRepository,
    private val time: TimeProvider,
) {
    suspend operator fun invoke(userId: String, windowMillis: Long = DEFAULT_WINDOW): List<Task> {
        val now = time.now()
        return repository.getUpcomingPending(userId, now, now + windowMillis)
    }

    private companion object {
        const val DEFAULT_WINDOW = 24L * 60 * 60 * 1000 // 24h
    }
}
