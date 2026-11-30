package com.example.foodguru.ui.recipes.create

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.data.enums.RecipeSource
import com.example.foodguru.data.local.entities.RecipeEntity
import com.example.foodguru.domain.repository.RecipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


private const val TAG: String = "CreateRecipeViewModel"


@HiltViewModel
class CreateRecipeViewModel @Inject constructor(
    private val recipeRepository: RecipeRepository
): ViewModel() {

    init {
        Log.d(
            TAG,
            "ViewModel init - this@CreateRecipeViewModel = $this"
        )
    }

    override fun onCleared() {
        Log.d(
            TAG,
            "ViewModel destroy - this@CreateRecipeViewModel = $this"
        )
        super.onCleared()
    }

    private val _uiState = MutableStateFlow(CreateRecipeUiState())
    val uiState = _uiState.asStateFlow()

    // Basic information

    fun updateName(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun updateCuisine(value: String) {
        _uiState.update { it.copy(cuisine = value) }
    }

    fun updateDifficulty(value: String) {
        _uiState.update { it.copy(difficulty = value) }
    }

    fun updateImageUri(uri: String?) {
        _uiState.update { it.copy(imageUri = uri) }
    }

    // Cooking details

    fun updatePrepTime(value: String) {
        _uiState.update { it.copy(prepTimeMinutes = value) }
    }

    fun updateCookTime(value: String) {
        _uiState.update { it.copy(cookTimeMinutes = value) }
    }

    fun updateServings(value: String) {
        _uiState.update { it.copy(servings = value) }
    }

    fun updateCalories(value: String) {
        _uiState.update { it.copy(caloriesPerServing = value) }
    }

    fun updateTags(value: String) {
        _uiState.update { it.copy(tags = value) }
    }

    // Ingredients

    fun updateIngredient(index: Int, value: String) {
        _uiState.update { state ->
            state.copy(
                ingredients = state.ingredients.toMutableList().apply {
                    this[index] = value
                }
            )
        }
    }

    fun addIngredient() {
        _uiState.update {
            it.copy(ingredients = it.ingredients + "")
        }
    }

    fun removeIngredient(index: Int) {
        _uiState.update { state ->
            if (index !in state.ingredients.indices) return@update state

            state.copy(
                ingredients = state.ingredients.filterIndexed { i, _ ->
                    i != index
                }
            )
        }
    }

    // Instructions

    fun updateInstruction(index: Int, value: String) {
        _uiState.update { state ->
            state.copy(
                instructions = state.instructions.toMutableList().apply {
                    this[index] = value
                }
            )
        }
    }

    fun addInstruction() {
        _uiState.update {
            it.copy(instructions = it.instructions + "")
        }
    }

    fun removeInstruction(index: Int) {
        _uiState.update { state ->
            if (index !in state.instructions.indices) return@update state

            state.copy(
                instructions = state.instructions.filterIndexed { i, _ ->
                    i != index
                }
            )
        }
    }

    // Save recipe

    fun saveRecipe(onSuccess: () -> Unit) {
        val state = _uiState.value

        if (state.name.isBlank()) {
            _uiState.update {
                it.copy(error = "Recipe name is required")
            }
            return
        }

        if (state.ingredients.none { it.isNotBlank() }) {
            _uiState.update {
                it.copy(error = "Add at least one ingredient")
            }
            return
        }

        if (state.instructions.none { it.isNotBlank() }) {
            _uiState.update {
                it.copy(error = "Add at least one instruction")
            }
            return
        }

        val entity = RecipeEntity(
            name = state.name.trim(),
            ingredients = state.ingredients.filter { it.isNotBlank() },
            instructions = state.instructions.filter { it.isNotBlank() },
            prepTimeMinutes = state.prepTimeMinutes.toLongOrNull() ?: 0L,
            cookTimeMinutes = state.cookTimeMinutes.toLongOrNull() ?: 0L,
            servings = state.servings.toLongOrNull() ?: 1L,
            difficulty = state.difficulty,
            cuisine = state.cuisine,
            caloriesPerServing = state.caloriesPerServing.toLongOrNull() ?: 0L,
            tags = state.tags.split(",")
                .map { it.trim() }
                .filter { it.isNotEmpty() },
            userId = null,
            image = state.imageUri,
            rating = 0.0,
            reviewCount = 0L,
            mealType = emptyList(),
            remoteId = null,
            source = RecipeSource.LOCAL
        )

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                recipeRepository.insertRecipe(entity)

                _uiState.value = CreateRecipeUiState()
                onSuccess()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Failed to save recipe"
                    )
                }
            }
        }
    }

}