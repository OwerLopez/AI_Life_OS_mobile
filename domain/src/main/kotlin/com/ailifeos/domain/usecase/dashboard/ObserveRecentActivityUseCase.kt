package com.ailifeos.domain.usecase.dashboard

import com.ailifeos.domain.model.ActivityItem
import com.ailifeos.domain.model.ActivityType
import com.ailifeos.domain.repository.NoteRepository
import com.ailifeos.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

/** Streams the most recent notes and tasks merged into a single activity feed. */
class ObserveRecentActivityUseCase @Inject constructor(
    private val noteRepository: NoteRepository,
    private val taskRepository: TaskRepository,
) {
    operator fun invoke(userId: String, limit: Int = DEFAULT_LIMIT): Flow<List<ActivityItem>> =
        combine(
            noteRepository.observeNotes(userId),
            taskRepository.observeTasks(userId),
        ) { notes, tasks ->
            val noteItems = notes.map {
                ActivityItem(it.id, it.title.ifBlank { "Untitled note" }, ActivityType.NOTE, it.updatedAt)
            }
            val taskItems = tasks.map {
                ActivityItem(it.id, it.title, ActivityType.TASK, it.updatedAt)
            }
            (noteItems + taskItems).sortedByDescending { it.timestamp }.take(limit)
        }

    private companion object {
        const val DEFAULT_LIMIT = 10
    }
}
