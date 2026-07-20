package com.ailifeos.domain.usecase.dashboard

import com.ailifeos.core.common.time.TimeProvider
import com.ailifeos.domain.model.DashboardStats
import com.ailifeos.domain.model.TaskStatus
import com.ailifeos.domain.repository.NoteRepository
import com.ailifeos.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

/**
 * Streams real dashboard metrics by combining the notes and tasks flows. Every
 * value is derived from persisted data — nothing here is hard-coded.
 */
class GetDashboardStatsUseCase @Inject constructor(
    private val noteRepository: NoteRepository,
    private val taskRepository: TaskRepository,
    private val time: TimeProvider,
) {
    operator fun invoke(userId: String): Flow<DashboardStats> =
        combine(
            noteRepository.observeNotes(userId),
            taskRepository.observeTasks(userId),
        ) { notes, tasks ->
            val weekAgo = time.now() - WEEK_MILLIS
            DashboardStats(
                totalNotes = notes.size,
                pendingTasks = tasks.count { it.status == TaskStatus.PENDING },
                completedTasks = tasks.count { it.status == TaskStatus.COMPLETED },
                notesThisWeek = notes.count { it.createdAt >= weekAgo },
            )
        }

    private companion object {
        const val WEEK_MILLIS = 7L * 24 * 60 * 60 * 1000
    }
}
