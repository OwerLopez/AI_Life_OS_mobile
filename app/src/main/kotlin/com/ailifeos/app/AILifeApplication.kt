package com.ailifeos.app

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.ailifeos.app.notification.NotificationChannels
import com.ailifeos.app.work.WorkScheduler
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

/**
 * Application entry point. Wires Hilt, the WorkManager factory (so workers can use
 * constructor injection), registers notification channels and schedules periodic
 * background work on first launch.
 */
@HiltAndroidApp
class AILifeApplication : Application(), Configuration.Provider {

    @Inject lateinit var workerFactory: HiltWorkerFactory
    @Inject lateinit var workScheduler: WorkScheduler

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun onCreate() {
        super.onCreate()
        NotificationChannels.createAll(this)
        workScheduler.schedulePeriodicWork()
    }
}
