package com.example.foodguru.presentation.recipes.create

data class CreateRecipeUiState(
    val name: String = "",
    val cuisine: String = "",
    val difficulty: String = "Easy",
    val imageUri: String? = null,
    val caloriesPerServing: String = "",
    val tags: String = "",
    val ingredients: List<String> = listOf(""),
    val instructions: List<String> = listOf(""),

    val nameError: String? = null,
    val cuisineError: String? = null,
    val caloriesError: String? = null,
    val ingredientsError: String? = null,
    val ingredientErrors: List<String?> = emptyList(),
    val instructionsError: String? = null,
    val instructionErrors: List<String?> = emptyList(),

    val error: String? = null,
    val successMessage: String? = null,
    val isLoading: Boolean = false
)