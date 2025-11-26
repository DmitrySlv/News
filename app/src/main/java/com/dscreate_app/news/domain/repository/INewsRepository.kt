package com.dscreate_app.news.domain.repository

import com.dscreate_app.news.domain.entity.Article
import com.dscreate_app.news.domain.entity.Language
import com.dscreate_app.news.domain.entity.RefreshConfig
import kotlinx.coroutines.flow.Flow

interface INewsRepository {

    fun getAllSubscriptions(): Flow<List<String>>

    fun startBackgroundRefresh(refreshConfig: RefreshConfig)

    fun getArticlesByTopics(topics: List<String>): Flow<List<Article>>

    suspend fun addSubscription(topic: String)

    suspend fun updateArticlesForTopic(topic: String, language: Language): Boolean

    suspend fun removeRemoveSubscription(topic: String)

    suspend fun updateArticlesForAllSubscriptions(language: Language): List<String>

    suspend fun clearAllArticles(topics: List<String>)

}