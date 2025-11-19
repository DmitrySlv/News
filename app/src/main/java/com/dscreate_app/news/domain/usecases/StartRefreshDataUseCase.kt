package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.data.mapper.toRefreshConfig
import com.dscreate_app.news.domain.repository.INewsRepository
import com.dscreate_app.news.domain.repository.ISettingsRepository
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

class StartRefreshDataUseCase @Inject constructor(
    private val newsRepository: INewsRepository,
    private val settingsRepository: ISettingsRepository
) {
    suspend operator fun invoke() {
        settingsRepository.getSettings()
            .map { it.toRefreshConfig() }
            .distinctUntilChanged()
            .onEach { newsRepository.startBackgroundRefresh(it) }
            .collect()
    }
}