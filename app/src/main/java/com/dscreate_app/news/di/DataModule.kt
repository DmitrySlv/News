package com.dscreate_app.news.di

import android.content.Context
import androidx.room.Room
import androidx.work.WorkManager
import com.dscreate_app.news.data.local.NewsDao
import com.dscreate_app.news.data.local.NewsDatabase
import com.dscreate_app.news.data.remote.NewsApiService
import com.dscreate_app.news.data.repository.NewsRepositoryImpl
import com.dscreate_app.news.data.repository.SettingsRepositoryImpl
import com.dscreate_app.news.domain.repository.INewsRepository
import com.dscreate_app.news.domain.repository.ISettingsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Binds
    @Singleton
    fun bindNewsRepository(impl: NewsRepositoryImpl): INewsRepository

    @Binds
    @Singleton
    fun bindSettingsRepository(impl: SettingsRepositoryImpl): ISettingsRepository

    companion object {

        @Provides
        @Singleton
        fun provideNewsDatabase(
            @ApplicationContext context: Context,
        ): NewsDatabase {
            return Room.databaseBuilder(
                context = context,
                klass = NewsDatabase::class.java,
                name = "news.db"
            )
                .fallbackToDestructiveMigration(true)
                .build()
        }

        @Provides
        @Singleton
        fun provideNewsDao(
            newsDatabase: NewsDatabase,
        ): NewsDao = newsDatabase.newsDao()

        @Provides
        @Singleton
        fun provideJson(): Json {
            return Json {
                ignoreUnknownKeys = true //игнорировать другие ключи в json, которых нет в моделях
                coerceInputValues = true //чтобы в переменных моделях исполховались дефолтные нас-ки
            }
        }

        @Provides
        @Singleton
        fun provideConverterFactory(
            json: Json
        ): Converter.Factory {
            return json.asConverterFactory("application/json".toMediaType())
        }

        @Provides
        @Singleton
        fun provideRetrofit(
            converterFactory: Converter.Factory
        ): Retrofit {
            return Retrofit.Builder()
                .baseUrl("https://newsapi.org/")
                .addConverterFactory(converterFactory)
                .build()
        }

        @Provides
        @Singleton
        fun provideApiService(
            retrofit: Retrofit
        ): NewsApiService {
            return retrofit.create()
        }

        @Provides
        @Singleton
        fun provideWorkManager(
           @ApplicationContext context: Context
        ): WorkManager {
            return WorkManager.getInstance(context)
        }
    }
}