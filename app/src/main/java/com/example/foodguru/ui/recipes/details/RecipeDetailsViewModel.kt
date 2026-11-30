package com.example.foodguru.ui.recipes.details

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.domain.repository.RecipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val TAG = "RecipeDetailsViewModel"
private const val RECIPE_ID_KEY = "recipe_id"

@HiltViewModel
class RecipeDetailsViewModel @Inject constructor(
    private val recipeRepository: RecipeRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val recipeId =
        savedStateHandle.getStateFlow(RECIPE_ID_KEY, -1L)

    private val _uiState = MutableStateFlow<RecipeDetailsUiState>(
        RecipeDetailsUiState.Loading
    )
    val uiState = _uiState.asStateFlow()

    init {
        Log.d(TAG, "ViewModel created: $this")

        observeRecipeDetails()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun observeRecipeDetails() {
        viewModelScope.launch {
            recipeId
                .flatMapLatest { id ->
                    flow {
                        emit(RecipeDetailsUiState.Loading)

                        if (id < 0) {
                            emit(
                                RecipeDetailsUiState.Empty(
                                    message = "Invalid recipe ID"
                                )
                            )
                            return@flow
                        }

                        val recipe = recipeRepository.getRecipeById(id)

                        emit(
                            if (recipe == null) {
                                RecipeDetailsUiState.Empty(
                                    message = "No recipe with such ID found"
                                )
                            } else {
                                RecipeDetailsUiState.Success(recipe)
                            }
                        )
                    }
                }
                .collect { state ->
                    _uiState.value = state
                }
        }
    }

    fun onSave() {
        // TODO: Save the recipe through the repository.
    }

    override fun onCleared() {
        Log.d(TAG, "ViewModel cleared: $this")
        super.onCleared()
    }
}
