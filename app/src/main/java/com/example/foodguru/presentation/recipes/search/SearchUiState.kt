package com.example.foodguru.presentation.recipes.search

import com.example.foodguru.domain.model.Recipe

//presentation
sealed class SearchUiState {
    data class Success(
        val recipes: List<Recipe>,
        val tags: List<Tag>,
        val selectedTags: List<Tag>,
        val searchResults: List<String>
    ) : SearchUiState()
    object Loading : SearchUiState()
//    data class Empty(val message: String?): SearchUiState()
    data class Error(val message: String?): SearchUiState()
}
