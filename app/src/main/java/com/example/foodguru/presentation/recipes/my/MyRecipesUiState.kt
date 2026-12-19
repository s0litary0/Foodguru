package com.example.foodguru.presentation.recipes.my

import com.example.foodguru.domain.model.Recipe

sealed class MyRecipesUiState {

    data object Loading : MyRecipesUiState()

    data class Success(
        val recipes: List<Recipe>
    ) : MyRecipesUiState()

    data object Empty : MyRecipesUiState()

    data class Error(
        val message: String
    ) : MyRecipesUiState()
}