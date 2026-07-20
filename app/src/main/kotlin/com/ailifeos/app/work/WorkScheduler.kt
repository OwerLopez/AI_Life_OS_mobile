package com.ailifeos.app.work

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/** Registers the app's recurring background work with WorkManager. */
@Singleton
class WorkScheduler @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    fun schedulePeriodicWork() {
        val workManager = WorkManager.getInstance(context)

        val networkConstraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val sync = PeriodicWorkRequestBuilder<SyncWorker>(6, TimeUnit.HOURS)
            .setConstraints(networkConstraints)
            .build()

        val reminders = PeriodicWorkRequestBuilder<ReminderWorker>(12, TimeUnit.HOURS)
            .build()

        val aiDigest = PeriodicWorkRequestBuilder<AIWorker>(1, TimeUnit.DAYS)
            .setConstraints(networkConstraints)
            .build()

        workManager.enqueueUniquePeriodicWork(SYNC, ExistingPeriodicWorkPolicy.KEEP, sync)
        workManager.enqueueUniquePeriodicWork(REMINDERS, ExistingPeriodicWorkPolicy.KEEP, reminders)
        workManager.enqueueUniquePeriodicWork(AI_DIGEST, ExistingPeriodicWorkPolicy.KEEP, aiDigest)
    }

    private companion object {
        const val SYNC = "work_sync"
        const val REMINDERS = "work_reminders"
        const val AI_DIGEST = "work_ai_digest"
    }
}
