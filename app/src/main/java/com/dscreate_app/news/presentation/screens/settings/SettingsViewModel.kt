package com.dscreate_app.news.presentation.screens.settings

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dscreate_app.news.domain.entity.Interval
import com.dscreate_app.news.domain.entity.Language
import com.dscreate_app.news.domain.usecases.GetSettingsUseCase
import com.dscreate_app.news.domain.usecases.UpdateIntervalUseCase
import com.dscreate_app.news.domain.usecases.UpdateLanguageUseCase
import com.dscreate_app.news.domain.usecases.UpdateNotificationsEnabledUseCase
import com.dscreate_app.news.domain.usecases.UpdateWifiOnlyUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val getSettingsUseCase: GetSettingsUseCase,
    private val updateIntervalUseCase: UpdateIntervalUseCase,
    private val updateLanguageUseCase: UpdateLanguageUseCase,
    private val updateNotificationsEnabledUseCase: UpdateNotificationsEnabledUseCase,
    private val updateWifiOnlyUseCase: UpdateWifiOnlyUseCase
): ViewModel() {

    private val _state = MutableStateFlow<SettingsState>(SettingsState.Initial)
    val state = _state.asStateFlow()

    init {
        getSettingsUseCase()
            .onEach { settings ->
                _state.update {
                    SettingsState.Configuration(
                        language = settings.language,
                        interval = settings.interval,
                        notificationsEnabled = settings.notificationsEnabled,
                        wifiOnly = settings.wifiOnly
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    fun processCommand(command: SettingsCommand) {
        viewModelScope.launch {
            when(command) {
                is SettingsCommand.SelectLanguage -> {
                    updateLanguageUseCase(command.language)
                }
                is SettingsCommand.SelectInterval -> {
                    updateIntervalUseCase(command.interval)
                }
                is SettingsCommand.SelectNotificationsEnabled -> {
                    updateNotificationsEnabledUseCase(command.enabled)
                }
                is SettingsCommand.SelectWifiOnly -> {
                    updateWifiOnlyUseCase(command.wifiOnly)
                }
            }
        }
    }
}

sealed interface SettingsCommand {

    data class SelectLanguage(val language: Language): SettingsCommand

    data class SelectInterval(val interval: Interval): SettingsCommand

    data class SelectNotificationsEnabled(val enabled: Boolean): SettingsCommand

    data class SelectWifiOnly(val wifiOnly: Boolean): SettingsCommand

}

sealed interface SettingsState {

    data object Initial : SettingsState

    data class Configuration(
        val language: Language,
        val interval: Interval,
        val notificationsEnabled: Boolean,
        val wifiOnly: Boolean,
        val languages: List<Language> = Language.entries,
        val intervals: List<Interval> = Interval.entries
    ): SettingsState
}