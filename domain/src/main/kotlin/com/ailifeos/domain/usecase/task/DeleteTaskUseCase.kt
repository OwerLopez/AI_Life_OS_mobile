package com.ailifeos.domain.usecase.task

import com.ailifeos.domain.repository.TaskRepository
import javax.inject.Inject

class DeleteTaskUseCase @Inject constructor(
    private val repository: TaskRepository,
) {
    suspend operator fun invoke(taskId: String) = repository.delete(taskId)
}
