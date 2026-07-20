package com.ailifeos.app.work

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.ailifeos.app.notification.NotificationChannels
import com.ailifeos.app.notification.NotificationHelper
import com.ailifeos.domain.usecase.auth.GetCurrentUserIdUseCase
import com.ailifeos.domain.usecase.sync.SyncUserDataUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

/** Periodically backs up unsynced notes/tasks to the cloud when the network allows. */
@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val getCurrentUserId: GetCurrentUserIdUseCase,
    private val syncUserData: SyncUserDataUseCase,
    private val notificationHelper: NotificationHelper,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val userId = getCurrentUserId() ?: return Result.success()
        return syncUserData(userId).fold(
            onSuccess = { count ->
                if (count > 0) {
                    notificationHelper.show(
                        channelId = NotificationChannels.SYNC,
                        title = "Sincronización completada",
                        message = "$count elemento(s) respaldados en la nube.",
                        notificationId = NOTIFICATION_ID,
                    )
                }
                Result.success()
            },
            onFailure = { Result.retry() },
        )
    }

    private companion object {
        const val NOTIFICATION_ID = 1001
    }
}
