package com.example.foodguru.data.remote.models


data class RecipesResponse(
    val recipes: List<NetworkRecipe>?,
    val total: Int,
    val skip: Int,
    val limit: Int
)