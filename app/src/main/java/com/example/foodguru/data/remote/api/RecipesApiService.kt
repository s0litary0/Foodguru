package com.example.foodguru.data.remote.api

import com.example.foodguru.data.remote.models.RecipesResponse
import retrofit2.http.GET


interface RecipesApiService {

    @GET("recipes")
    suspend fun getAllRecipes(): RecipesResponse
}