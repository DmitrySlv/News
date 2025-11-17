package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.INewsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.coroutineContext

class AddSubscriptionUseCase @Inject constructor(
   private val newsRepository: INewsRepository
) {
   suspend operator fun invoke(topic: String) {
       newsRepository.addSubscription(topic)
       //Для правильного обновления текста в поле ввода в разных корутинах в одном контексте
       CoroutineScope(coroutineContext).launch {
           newsRepository.updateArticlesForTopic(topic)
       }
   }
}
