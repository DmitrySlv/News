package com.dscreate_app.news.data.remote


import com.dscreate_app.news.domain.entity.Language
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {

    @GET("v2/everything?apiKey=a11b0014873542b2821103589d12029a")
    suspend fun loadArticles(
        @Query("q") topic: String,
        @Query("language") language: String
    ): NewsResponseDto


}