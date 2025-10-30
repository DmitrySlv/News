package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.INewsRepository
import javax.inject.Inject

class RemoveSubscriptionUseCase @Inject constructor(
   private val repository: INewsRepository
) {
   suspend operator fun invoke(topic: String) {
       repository.removeRemoveSubscription(topic)
   }
}
