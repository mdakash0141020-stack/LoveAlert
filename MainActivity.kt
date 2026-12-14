package com.lovealert.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(32, 48, 32, 32) }
        layout.addView(TextView(this).apply { text = "Love Alert ❤️\n\nএই অ্যাপটি এখন শুধু এই ফোনে আসা নোটিফিকেশন শনাক্ত করার নমুনা। অন্য ফোনে পাঠায় না।"; textSize = 20f })
        layout.addView(Button(this).apply { text = "Notification Access সেটিংস খুলুন"; setOnClickListener { startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) } })
        setContentView(layout)
    }
}
