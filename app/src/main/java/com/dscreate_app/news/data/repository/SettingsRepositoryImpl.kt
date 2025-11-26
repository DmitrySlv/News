package com.dscreate_app.news.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.dscreate_app.news.data.mapper.toInterval
import com.dscreate_app.news.domain.entity.Interval
import com.dscreate_app.news.domain.entity.Language
import com.dscreate_app.news.domain.entity.Settings
import com.dscreate_app.news.domain.repository.ISettingsRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepositoryImpl @Inject constructor(
    @param:ApplicationContext private val context: Context
) : ISettingsRepository {
    
    private val languageKey = stringPreferencesKey("language")
    private val intervalKey = intPreferencesKey("interval")
    private val notificationEnabledKey = booleanPreferencesKey("notification_enabled")
    private val wifiOnlyKey = booleanPreferencesKey("wifi_only")

    override fun getSettings(): Flow<Settings> {
      return context.dataStore.data.map { preferences ->
          val languageAsString = preferences[languageKey] ?: Settings.DEFAULT_LANGUAGE.name
          val language = Language.valueOf(languageAsString)

          val interval = preferences[intervalKey]?.toInterval() ?: Settings.DEFAULT_INTERVAL

          val notificationEnabled = preferences[notificationEnabledKey] ?: Settings.DEFAULT_NOTIFICATIONS_ENABLED

          val wifiOnly = preferences[wifiOnlyKey] ?: Settings.DEFAULT_WIFI_ONLY

          Settings(
             language = language,
              interval = interval,
              wifiOnly = wifiOnly,
              notificationsEnabled = notificationEnabled
          )
        }
    }

    override suspend fun updateLanguage(language: Language) {
        context.dataStore.edit { preferences ->
            preferences[languageKey] = language.name
        }
    }

    override suspend fun updateInterval(minutes: Int) {
        context.dataStore.edit { preferences ->
            preferences[intervalKey] = minutes
        }
    }

    override suspend fun updateNotificationEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[notificationEnabledKey] = enabled
        }
    }

    override suspend fun updateWifiOnly(wifiOnly: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[wifiOnlyKey] = wifiOnly
        }
    }
}