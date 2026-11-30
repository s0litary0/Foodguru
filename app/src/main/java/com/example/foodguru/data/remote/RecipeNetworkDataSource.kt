package com.example.foodguru.data.remote

import com.example.foodguru.data.remote.api.RecipesApiService
import com.example.foodguru.data.remote.models.NetworkRecipe
import javax.inject.Inject


class RecipeNetworkDataSource @Inject constructor(
    private val api: RecipesApiService
) {
    suspend fun fetchRecipes(): List<NetworkRecipe> {
        return api.getAllRecipes().recipes.orEmpty()
    }
}