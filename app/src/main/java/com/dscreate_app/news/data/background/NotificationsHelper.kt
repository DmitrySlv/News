package com.dscreate_app.news.data.background

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.getSystemService
import com.dscreate_app.news.R
import com.dscreate_app.news.presentation.MainActivity
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class NotificationsHelper @Inject constructor(
    @param:ApplicationContext private val context: Context
) {

    private val notificationManager = context.getSystemService<NotificationManager>()

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                context.getString(R.string.new_articles),
                NotificationManager.IMPORTANCE_DEFAULT //будет звук и иконка, но не будет всплывающего окна
            )
            notificationManager?.createNotificationChannel(channel)
        }
    }

    fun showNewArticlesNotification(topics: List<String>) {
        val intent = Intent(context, MainActivity::class.java).apply {
            //Добавляет поведение pendingintent, которое не запускает новую Activity поверх предыдущей по нажатию на уведомление.
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            PENDING_INTENT_RC,
            intent,
            //FLAG_UPDATE_CURRENT если уже был создан pendingintent то обновит его. А FLAG_IMMUTABLE после создания pendingintent менять нельзя.
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_breaking_news)
            .setContentTitle(context.getString(R.string.new_articles_notification))
            .setContentIntent(pendingIntent)
            .setAutoCancel(true) //автоматич закрывает сообщение pendingintent
            .setContentText(
                context.getString(
                    R.string.update_subscriptions,
                    topics.size,
                    topics.joinToString { ", " })
            )
            .build()
        notificationManager?.notify(NOTIFICATION_ID, notification) //id - нужен для того чтобы не висело несколько разных уведомлений от сервиса
    }

    companion object {
        private const val CHANNEL_ID = "new_articles"
        private const val NOTIFICATION_ID = 100
        private const val PENDING_INTENT_RC = 200
    }
}