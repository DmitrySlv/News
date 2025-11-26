package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.INewsRepository
import javax.inject.Inject

class RemoveSubscriptionUseCase @Inject constructor(
   private val newsRepository: INewsRepository
) {
   suspend operator fun invoke(topic: String) {
       newsRepository.removeRemoveSubscription(topic)
   }
}
