package com.example.foodguru.presentation.home

import com.example.foodguru.domain.model.Recipe


sealed class HomeUiState {
    data class Success(val recipeOfTheDay: Recipe) : HomeUiState()
    data object Loading : HomeUiState()
    data class Empty(val message: String?) : HomeUiState()
    data class Error(val message: String?) : HomeUiState()
}
