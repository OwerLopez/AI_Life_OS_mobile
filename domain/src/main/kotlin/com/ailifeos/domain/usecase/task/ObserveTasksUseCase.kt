package com.ailifeos.domain.usecase.task

import com.ailifeos.domain.model.Task
import com.ailifeos.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveTasksUseCase @Inject constructor(
    private val repository: TaskRepository,
) {
    operator fun invoke(userId: String): Flow<List<Task>> = repository.observeTasks(userId)
}
