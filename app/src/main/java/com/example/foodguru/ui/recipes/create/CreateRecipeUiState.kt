package com.example.foodguru.ui.recipes.create

data class CreateRecipeUiState(
    val name: String = "",
    val cuisine: String = "",
    val difficulty: String = "Easy",
    val imageUri: String? = null,
    val prepTimeMinutes: String = "",
    val cookTimeMinutes: String = "",
    val servings: String = "1",
    val caloriesPerServing: String = "",
    val ingredients: List<String> = listOf(""),
    val instructions: List<String> = listOf(""),
    val tags: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)