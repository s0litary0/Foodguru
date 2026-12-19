package com.example.foodguru.di

import android.content.Context
import com.example.foodguru.data.local.AppDatabase
import com.example.foodguru.data.local.dao.RecipeDao
import com.example.foodguru.data.local.RecipeLocalDataSource
import com.example.foodguru.data.remote.firebase.FirebaseAuthDataSource
import com.example.foodguru.data.remote.RecipeNetworkDataSource
import com.example.foodguru.data.remote.api.RecipesApiService
import com.google.firebase.auth.FirebaseAuth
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
        recipeDao: RecipeDao,
        firebaseAuth: FirebaseAuth
    ): RecipeLocalDataSource {
        return RecipeLocalDataSource(
            recipeDao,
            firebaseAuth
        )
    }

    @Provides
    @Singleton
    fun provideRecipeRemoteDataSource(
        recipesApiService: RecipesApiService
    ): RecipeNetworkDataSource {
        return RecipeNetworkDataSource(
            recipesApiService
        )
    }

    @Provides
    @Singleton
    fun provideFirebaseAuthDataSource(
        firebaseAuth: FirebaseAuth
    ): FirebaseAuthDataSource {
        return FirebaseAuthDataSource(
            firebaseAuth = firebaseAuth
        )
    }


    @Provides
    @IoDispatcher
    fun provideIoDispatcher(): CoroutineDispatcher = Dispatchers.IO
}