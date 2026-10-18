package com.example.foodguru.features.details

import com.example.foodguru.data.model.Recipe


sealed class RecipeDetailsUiState {
    data class Success(val recipe: Recipe) : RecipeDetailsUiState()
    object Loading : RecipeDetailsUiState()
    data class Empty(val message: String?) : RecipeDetailsUiState()
    data class Error(val message: String?) : RecipeDetailsUiState()
}