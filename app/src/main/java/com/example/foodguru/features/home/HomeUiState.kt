package com.example.foodguru.features.home

import com.example.foodguru.data.model.Recipe


sealed class HomeUiState {
    data class Success(val recipeOfTheDay: Recipe) : HomeUiState()
    data object Loading : HomeUiState()
    data class Empty(val message: String?) : HomeUiState()
    data class Error(val message: String?) : HomeUiState()
}
