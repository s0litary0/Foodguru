package com.example.foodguru.di

import com.example.foodguru.data.repository.AuthRepositoryImpl
import com.example.foodguru.data.repository.RecipeRepositoryImpl
import com.example.foodguru.data.repository.SettingsRepositoryImpl
import com.example.foodguru.domain.repository.AuthRepository
import com.example.foodguru.domain.repository.RecipeRepository
import com.example.foodguru.domain.repository.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRecipeRepository(impl: RecipeRepositoryImpl): RecipeRepository


    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        impl: SettingsRepositoryImpl
    ): SettingsRepository
}