package com.dscreate_app.news.data.background

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.dscreate_app.news.domain.usecases.UpdateSubscribedArticlesUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class RefreshDataWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val updateSubscribedArticlesUseCase: UpdateSubscribedArticlesUseCase,
    private val notificationsHelper: NotificationsHelper
): CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        Log.d("RefreshDataWorker", "Start")
       updateSubscribedArticlesUseCase()
        Log.d("RefreshDataWorker", "Finish")
        notificationsHelper.showNewArticlesNotification(listOf())
        return Result.success()
    }
}