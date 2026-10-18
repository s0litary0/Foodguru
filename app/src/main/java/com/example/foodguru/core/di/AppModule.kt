package com.example.foodguru.core.di

import android.app.Application
import android.content.Context
import com.example.foodguru.core.database.AppDatabase
import com.example.foodguru.core.database.dao.RecipeDao
import com.example.foodguru.data.local.RecipeLocalDataSource
import com.example.foodguru.data.repository.RecipeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApplicationContext(application: Application): Context {
        return application.applicationContext
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun provideRecipeDao(database: AppDatabase): RecipeDao {
        return database.recipeDao()
    }

    @Provides
    @Singleton
    fun provideRecipeLocalDataSource(
        recipeDao: RecipeDao
    ): RecipeLocalDataSource {
        return RecipeLocalDataSource(
            recipeDao
        )
    }

    @Provides
    @Singleton
    fun provideDispatcher(): CoroutineDispatcher = Dispatchers.IO

    @Provides
    @Singleton
    fun provideRecipeRepository(
        localDataSource: RecipeLocalDataSource
    ): RecipeRepository {
        return RecipeRepository(
            localDataSource
        )
    }

}