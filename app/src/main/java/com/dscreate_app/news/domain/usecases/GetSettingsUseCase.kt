package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.ISettingsRepository
import javax.inject.Inject

class GetSettingsUseCase @Inject constructor(
    private val settingsRepository: ISettingsRepository
) {
    operator fun invoke() = settingsRepository.getSettings()
}