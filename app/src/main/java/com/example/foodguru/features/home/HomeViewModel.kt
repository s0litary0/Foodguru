package com.example.foodguru.features.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.data.repository.RecipeRepository
import com.example.foodguru.navigation.Home
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


private const val TAG: String = "HomeViewModel"


@HiltViewModel
class HomeViewModel @Inject constructor (
    private val recipeRepository: RecipeRepository
) : ViewModel() {
    private val _uiState: MutableStateFlow<HomeUiState> =
        MutableStateFlow(
            HomeUiState.Loading
        )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        Log.d(TAG, "ViewModel init - this@HomeViewModel = $this")

        viewModelScope.launch {
            try {
                recipeRepository.refreshRecipesIfEmpty()
                getRecipeOfTheDay()
            } catch (e: Exception) {
                _uiState.update {
                    HomeUiState.Error(e.message)
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        Log.d(TAG, "ViewModel onCleared - this@HomeViewModel = $this")
    }

    suspend fun getRecipeOfTheDay() {
        _uiState.update { HomeUiState.Loading }
        try {
            val recipe = recipeRepository.getRecipeOfTheDay()
            if (recipe == null) {
                _uiState.update { HomeUiState.Empty(message = "No recipe found") }
            } else {
                _uiState.update { HomeUiState.Success(recipeOfTheDay = recipe) }
            }
        } catch (e: Exception) {
            _uiState.update { HomeUiState.Error(message = e.message) }
        }

    }
}
