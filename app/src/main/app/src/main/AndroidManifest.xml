package com.lovealert.app

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

class AlertNotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        // Demo only: do not read, save, or transmit message content.
        Log.d("LoveAlert", "Notification received from: ${sbn?.packageName}")
    }
}
