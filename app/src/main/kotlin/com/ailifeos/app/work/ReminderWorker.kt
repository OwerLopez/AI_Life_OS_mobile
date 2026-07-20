package com.ailifeos.app.work

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.ailifeos.app.notification.NotificationChannels
import com.ailifeos.app.notification.NotificationHelper
import com.ailifeos.domain.usecase.auth.GetCurrentUserIdUseCase
import com.ailifeos.domain.usecase.task.GetUpcomingTasksUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

/** Notifies the user about pending tasks whose deadline is within the next 24 hours. */
@HiltWorker
class ReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val getCurrentUserId: GetCurrentUserIdUseCase,
    private val getUpcomingTasks: GetUpcomingTasksUseCase,
    private val notificationHelper: NotificationHelper,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val userId = getCurrentUserId() ?: return Result.success()
        val upcoming = runCatching { getUpcomingTasks(userId) }.getOrElse { return Result.retry() }
        if (upcoming.isNotEmpty()) {
            val message = if (upcoming.size == 1) {
                "\"${upcoming.first().title}\" vence pronto."
            } else {
                "${upcoming.size} tareas vencen en las próximas 24 horas."
            }
            notificationHelper.show(
                channelId = NotificationChannels.REMINDERS,
                title = "Tareas próximas",
                message = message,
                notificationId = NOTIFICATION_ID,
            )
        }
        return Result.success()
    }

    private companion object {
        const val NOTIFICATION_ID = 1002
    }
}
