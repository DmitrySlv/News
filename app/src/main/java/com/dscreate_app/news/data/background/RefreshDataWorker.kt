package com.dscreate_app.news.data.background

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.dscreate_app.news.domain.usecases.UpdateSubscribedArticlesUseCase

class RefreshDataWorker(
    context: Context,
    params: WorkerParameters,
    private val updateSubscribedArticlesUseCase: UpdateSubscribedArticlesUseCase
): CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        Log.d("RefreshDataWorker", "Start")
       updateSubscribedArticlesUseCase()
        Log.d("RefreshDataWorker", "Finish")

        return Result.success()
    }
}