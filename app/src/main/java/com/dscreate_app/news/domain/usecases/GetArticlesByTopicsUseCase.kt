package com.dscreate_app.news.domain.usecases

import com.dscreate_app.news.domain.entity.Article
import com.dscreate_app.news.domain.repository.INewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetArticlesByTopicsUseCase @Inject constructor(
   private val repository: INewsRepository
) {
    operator fun invoke(topics: List<String>): Flow<List<Article>> {
       return repository.getArticlesByTopics(topics)
   }
}
