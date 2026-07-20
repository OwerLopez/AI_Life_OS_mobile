package com.ailifeos.app.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.content.getSystemService

/** Centralizes notification channel definitions and their one-time registration. */
object NotificationChannels {

    const val REMINDERS = "channel_reminders"
    const val SYNC = "channel_sync"
    const val GENERAL = "channel_general"

    fun createAll(context: Context) {
        val manager = context.getSystemService<NotificationManager>() ?: return
        manager.createNotificationChannel(
            NotificationChannel(
                REMINDERS,
                "Recordatorios de tareas",
                NotificationManager.IMPORTANCE_HIGH,
            ).apply { description = "Avisos de tareas próximas a vencer" },
        )
        manager.createNotificationChannel(
            NotificationChannel(
                SYNC,
                "Sincronización y resúmenes",
                NotificationManager.IMPORTANCE_DEFAULT,
            ).apply { description = "Resultados de sincronización y resúmenes diarios" },
        )
        manager.createNotificationChannel(
            NotificationChannel(
                GENERAL,
                "General",
                NotificationManager.IMPORTANCE_DEFAULT,
            ).apply { description = "Notificaciones generales" },
        )
    }
}
