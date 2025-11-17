package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.entity.Interval
import com.dscreate_app.news.domain.repository.ISettingsRepository
import javax.inject.Inject

class UpdateIntervalUseCase @Inject constructor(
    private val settingsRepository: ISettingsRepository,
) {
    suspend operator fun invoke(interval: Interval) =
        settingsRepository.updateInterval(interval.minutes)
}