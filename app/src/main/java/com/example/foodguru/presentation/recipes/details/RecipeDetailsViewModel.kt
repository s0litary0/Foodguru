package com.example.foodguru.presentation.recipes.details

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.domain.repository.AuthRepository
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
    private val savedStateHandle: SavedStateHandle,
    private val authRepository: AuthRepository
) : ViewModel() {

    companion object {
        private const val TAG = "RecipeDetailsViewModel"
        private const val RECIPE_ID_KEY = "recipe_id"
    }

    private val recipeId =
        savedStateHandle.getStateFlow(RECIPE_ID_KEY, -1L)

    private val _uiState =
        MutableStateFlow<RecipeDetailsUiState>(
            RecipeDetailsUiState.Loading
        )

    val uiState = _uiState.asStateFlow()

    init {
        Log.d(TAG, "ViewModel created: $this")
        Log.d(TAG, "Initial recipe ID: ${recipeId.value}")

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
                                    "Invalid recipe ID"
                                )
                            )
                            return@flow
                        }

                        emit(loadRecipe(id))
                    }
                }
                .collect { state ->
                    _uiState.value = state
                }
        }
    }

    private suspend fun loadRecipe(
        id: Long
    ): RecipeDetailsUiState {
        Log.d(TAG, "Loading recipe ID: $id")

        return try {
            val recipe = recipeRepository.getRecipeById(id)

            Log.d(
                TAG,
                "Recipe result: id=${recipe?.id}, name=${recipe?.name}"
            )

            if (recipe == null) {
                RecipeDetailsUiState.Empty(
                    "Recipe with ID $id not found"
                )
            } else {
                RecipeDetailsUiState.Success(recipe, userId = authRepository.getCurrentUser()?.uid)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load recipe ID: $id", e)

            RecipeDetailsUiState.Error(
                e.message ?: "Failed to load recipe"
            )
        }
    }

    fun onSave() {
        // TODO
    }

    override fun onCleared() {
        Log.d(TAG, "ViewModel cleared: $this")
        super.onCleared()
    }
}