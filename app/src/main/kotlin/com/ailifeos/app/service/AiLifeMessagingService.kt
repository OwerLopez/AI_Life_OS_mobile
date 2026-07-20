package com.ailifeos.app.service

import com.ailifeos.app.notification.NotificationChannels
import com.ailifeos.app.notification.NotificationHelper
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/** Receives Firebase Cloud Messaging pushes and surfaces them as local notifications. */
@AndroidEntryPoint
class AiLifeMessagingService : FirebaseMessagingService() {

    @Inject lateinit var notificationHelper: NotificationHelper

    override fun onMessageReceived(message: RemoteMessage) {
        val title = message.notification?.title
            ?: message.data["title"]
            ?: "AI Life OS"
        val body = message.notification?.body
            ?: message.data["body"]
            ?: return
        notificationHelper.show(
            channelId = NotificationChannels.GENERAL,
            title = title,
            message = body,
            notificationId = System.currentTimeMillis().toInt(),
        )
    }

    override fun onNewToken(token: String) {
        // The refreshed FCM token would be registered with the backend here.
        super.onNewToken(token)
    }
}
