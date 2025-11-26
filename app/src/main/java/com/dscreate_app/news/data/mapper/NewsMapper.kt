package com.dscreate_app.news.data.mapper

import com.dscreate_app.news.data.local.ArticleDbModel
import com.dscreate_app.news.data.remote.NewsResponseDto
import com.dscreate_app.news.domain.entity.Article
import com.dscreate_app.news.domain.entity.Interval
import com.dscreate_app.news.domain.entity.Language
import java.text.SimpleDateFormat
import java.util.Locale

fun NewsResponseDto.toDbModels(topic: String): List<ArticleDbModel> {
    return articles.map {
        ArticleDbModel(
            title = it.title,
            description = it.description,
            imageUrl = it.urlToImage,
            publishedAt = it.publishedAt.toTimesTamp(),
            topic = topic,
            sourceName = it.source.name,
            url = it.url
        )
    }
}

fun Language.toQueryParam(): String {
    return when(this) {
        Language.ENGLISH -> "en"
        Language.RUSSIAN -> "ru"
        Language.FRENCH -> "fr"
        Language.GERMAN -> "de"
    }
}

private fun String.toTimesTamp(): Long {
    val dateFormatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
    return dateFormatter.parse(this)?.time ?: System.currentTimeMillis()
}

fun List<ArticleDbModel>.toEntities(): List<Article> {
    return map {
        Article(
            title = it.title,
            description = it.description,
            imageUrl = it.imageUrl,
            publishedAt = it.publishedAt,
            sourceName = it.sourceName,
            url = it.url
        )
    }.distinct()
}

fun Int.toInterval(): Interval {
    return Interval.entries.first { it.minutes == this } //.entries - получение всех коллекций у enum класса.
}