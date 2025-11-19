package com.dscreate_app.news.domain.repository

import com.dscreate_app.news.domain.entity.Article
import com.dscreate_app.news.domain.entity.RefreshConfig
import kotlinx.coroutines.flow.Flow

interface INewsRepository {

    fun getAllSubscriptions(): Flow<List<String>>

    fun startBackgroundRefresh(refreshConfig: RefreshConfig)

    fun getArticlesByTopics(topics: List<String>): Flow<List<Article>>

    suspend fun addSubscription(topic: String)

    suspend fun updateArticlesForTopic(topic: String)

    suspend fun removeRemoveSubscription(topic: String)

    suspend fun updateArticlesForAllSubscriptions()

    suspend fun clearAllArticles(topics: List<String>)

}