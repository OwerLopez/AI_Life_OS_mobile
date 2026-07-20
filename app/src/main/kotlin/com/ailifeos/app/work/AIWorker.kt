package com.ailifeos.app.work

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.ailifeos.app.notification.NotificationChannels
import com.ailifeos.app.notification.NotificationHelper
import com.ailifeos.domain.usecase.ai.GenerateNotesDigestUseCase
import com.ailifeos.domain.usecase.auth.GetCurrentUserIdUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import com.ailifeos.core.common.result.onSuccess

/**
 * Generates a daily AI "brain digest" of recent notes. No-ops gracefully when AI is
 * not configured — it never posts a fabricated summary.
 */
@HiltWorker
class AIWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val getCurrentUserId: GetCurrentUserIdUseCase,
    private val generateDigest: GenerateNotesDigestUseCase,
    private val notificationHelper: NotificationHelper,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val userId = getCurrentUserId() ?: return Result.success()
        generateDigest(userId).onSuccess { digest ->
            notificationHelper.show(
                channelId = NotificationChannels.SYNC,
                title = "Tu resumen diario",
                message = digest,
                notificationId = NOTIFICATION_ID,
            )
        }
        // On failure (e.g. AI not configured) we simply skip — no notification.
        return Result.success()
    }

    private companion object {
        const val NOTIFICATION_ID = 1003
    }
}
