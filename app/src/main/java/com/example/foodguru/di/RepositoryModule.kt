package com.example.foodguru.di

import com.example.foodguru.data.repository.AuthRepositoryImpl
import com.example.foodguru.data.repository.RecipeRepositoryImpl
import com.example.foodguru.domain.repository.AuthRepository
import com.example.foodguru.domain.repository.RecipeRepository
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
}