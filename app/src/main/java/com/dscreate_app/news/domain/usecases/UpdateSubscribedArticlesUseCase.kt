package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.INewsRepository
import javax.inject.Inject

class UpdateSubscribedArticlesUseCase @Inject constructor(
   private val newsRepository: INewsRepository
) {
   suspend operator fun invoke() {
       newsRepository.updateArticlesForAllSubscriptions()
   }
}
