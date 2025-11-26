package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.ISettingsRepository
import javax.inject.Inject

class UpdateNotificationsEnabledUseCase @Inject constructor(
    private val settingsRepository: ISettingsRepository,
) {
    suspend operator fun invoke(enabled: Boolean) =
        settingsRepository.updateNotificationEnabled(enabled)
}