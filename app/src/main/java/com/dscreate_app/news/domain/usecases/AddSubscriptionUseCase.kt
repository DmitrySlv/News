package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.INewsRepository
import javax.inject.Inject

class AddSubscriptionUseCase @Inject constructor(
   private val repository: INewsRepository
) {
   suspend operator fun invoke(topic: String) {
       repository.addSubscription(topic)
       repository.updateArticlesForTopic(topic)
   }
}
