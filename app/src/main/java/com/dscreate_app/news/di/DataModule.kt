package com.dscreate_app.news.di

import android.content.Context
import androidx.room.Room
import com.dscreate_app.news.data.local.NewsDao
import com.dscreate_app.news.data.local.NewsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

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
    }
}