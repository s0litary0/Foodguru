package com.example.foodguru.ui.recipes.details

import com.example.foodguru.domain.model.Recipe


sealed class RecipeDetailsUiState {
    data class Success(val recipe: Recipe) : RecipeDetailsUiState()
    object Loading : RecipeDetailsUiState()
    data class Empty(val message: String?) : RecipeDetailsUiState()
    data class Error(val message: String?) : RecipeDetailsUiState()
}