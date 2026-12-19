package com.example.foodguru.presentation.recipes.create

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.domain.model.RecipeSource
import com.example.foodguru.data.local.entities.RecipeEntity
import com.example.foodguru.domain.repository.AuthRepository
import com.example.foodguru.domain.repository.RecipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException


private const val TAG: String = "CreateRecipeViewModel"


@HiltViewModel
class CreateRecipeViewModel @Inject constructor(
    private val recipeRepository: RecipeRepository,
    private val authRepository: AuthRepository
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

    fun updateName(value: String) {
        _uiState.update {
            it.copy(
                name = value,
                nameError = null,
                error = null,
                successMessage = null
            )
        }
    }

    fun updateCuisine(value: String) {
        _uiState.update {
            it.copy(
                cuisine = value,
                cuisineError = null,
                error = null
            )
        }
    }

    fun updateDifficulty(value: String) {
        _uiState.update { it.copy(difficulty = value) }
    }

    fun updateImageUri(uri: String?) {
        _uiState.update { it.copy(imageUri = uri) }
    }

    fun updateCalories(value: String) {
        _uiState.update {
            it.copy(
                caloriesPerServing = value,
                caloriesError = null,
                error = null,
                successMessage = null
            )
        }
    }

    fun updateIngredients(ingredients: List<String>) {
        _uiState.update {
            it.copy(
                ingredients = ingredients,
                ingredientsError = null,
                ingredientErrors = emptyList(),
                error = null
            )
        }
    }

    fun addIngredient() {
        _uiState.update {
            it.copy(ingredients = it.ingredients + "")
        }
    }

    fun updateInstructions(instructions: List<String>) {
        _uiState.update {
            it.copy(
                instructions = instructions,
                instructionsError = null,
                instructionErrors = emptyList(),
                error = null
            )
        }
    }

    fun addInstruction() {
        _uiState.update {
            it.copy(instructions = it.instructions + "")
        }
    }

    fun saveRecipe(onSuccess: () -> Unit) {
        val state = _uiState.value

        val nameError = if (state.name.isBlank()) {
            "Recipe name is required"
        } else {
            null
        }

        val ingredientErrors = state.ingredients.map { ingredient ->
            if (ingredient.isBlank()) {
                "Ingredient cannot be empty"
            } else {
                null
            }
        }

        val ingredientsError =
            if (state.ingredients.none { it.isNotBlank() }) {
                "Add at least one ingredient"
            } else {
                null
            }

        val instructionErrors = state.instructions.map { instruction ->
            if (instruction.isBlank()) {
                "Instruction cannot be empty"
            } else {
                null
            }
        }

        val instructionsError =
            if (state.instructions.none { it.isNotBlank() }) {
                "Add at least one instruction"
            } else {
                null
            }

        val calories = state.caloriesPerServing.toDoubleOrNull()

        val caloriesError = when {
            state.caloriesPerServing.isBlank() -> null
            calories == null -> "Enter a valid number"
            calories < 0 -> "Calories cannot be negative"
            else -> null
        }

        _uiState.update {
            it.copy(
                nameError = nameError,
                ingredientsError = ingredientsError,
                ingredientErrors = ingredientErrors,
                instructionsError = instructionsError,
                instructionErrors = instructionErrors,
                caloriesError = caloriesError,
                error = null,
                successMessage = null
            )
        }

        if (
            nameError != null ||
            ingredientsError != null ||
            ingredientErrors.any { it != null } ||
            instructionsError != null ||
            instructionErrors.any { it != null } ||
            caloriesError != null
        ) {
            return
        }

        val entity = RecipeEntity(
            name = state.name.trim(),
            ingredients = state.ingredients.filter { it.isNotBlank() },
            instructions = state.instructions.filter { it.isNotBlank() },
            caloriesPerServing = calories,
            cuisine = state.cuisine.trim().ifBlank { null },
            difficulty = state.difficulty,
            image = state.imageUri,
            tags = state.tags.split(",")
                .map { it.trim() }
                .filter { it.isNotEmpty() },
            userId = authRepository.getCurrentUser()?.uid,
            source = RecipeSource.FIRESTORE
        )

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    successMessage = null
                )
            }

            try {
                recipeRepository.createRecipe(entity)

                _uiState.value = CreateRecipeUiState(
                    successMessage = "Recipe created successfully"
                )

                onSuccess()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Failed to create recipe", e)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.localizedMessage
                            ?: "Failed to save recipe"
                    )
                }
            }
        }
    }

}