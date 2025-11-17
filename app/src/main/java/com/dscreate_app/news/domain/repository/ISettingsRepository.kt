package com.dscreate_app.news.domain.repository

import com.dscreate_app.news.domain.entity.Interval
import com.dscreate_app.news.domain.entity.Language
import com.dscreate_app.news.domain.entity.Settings
import kotlinx.coroutines.flow.Flow

interface ISettingsRepository {

    fun getSettings(): Flow<Settings>

    suspend fun updateLanguage(language: Language)

    suspend fun updateInterval(minutes: Int)

    suspend fun updateNotificationEnabled(enabled: Boolean)

    suspend fun updateWifiOnly(wifiOnly: Boolean)

}