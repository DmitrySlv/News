package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.repository.INewsRepository
import javax.inject.Inject

class ClearAllArticlesUseCase @Inject constructor(
   private val repository: INewsRepository
) {
   suspend operator fun invoke(topics: List<String>) {
       repository.clearAllArticles(topics)
   }
}
