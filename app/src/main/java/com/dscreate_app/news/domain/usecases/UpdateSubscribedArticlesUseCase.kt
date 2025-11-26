package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.INewsRepository
import com.dscreate_app.news.domain.repository.ISettingsRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class UpdateSubscribedArticlesUseCase @Inject constructor(
   private val newsRepository: INewsRepository,
   private val settingsRepository: ISettingsRepository,
) {
   suspend operator fun invoke(): List<String> {
      val settings = settingsRepository.getSettings().first()
      return newsRepository.updateArticlesForAllSubscriptions(settings.language)
   }
}
