package com.example.foodguru.presentation.recipes.edit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.data.local.entities.RecipeEntity
import com.example.foodguru.domain.model.RecipeSource
import com.example.foodguru.domain.repository.AuthRepository
import com.example.foodguru.domain.repository.RecipeRepository
import com.example.foodguru.presentation.recipes.create.CreateRecipeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException


private const val TAG: String = "EditRecipeViewModel"


@HiltViewModel
class EditRecipeViewModel @Inject constructor(
    private val recipeRepository: RecipeRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateRecipeUiState())
    val uiState = _uiState.asStateFlow()

    private var recipeRemoteId: String? = null

    fun loadRecipe(remoteId: String) {
        if (recipeRemoteId == remoteId && _uiState.value.isLoading) {
            return
        }

        recipeRemoteId = remoteId

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val recipe = recipeRepository.getRecipeByRemoteId(remoteId)

                if (recipe == null) {
                    throw Exception("No recipe")
                }

                _uiState.value = CreateRecipeUiState(
                    name = recipe.name,
                    cuisine = recipe.cuisine.orEmpty(),
                    difficulty = recipe.difficulty.orEmpty(),
                    imageUri = recipe.image,
                    ingredients = recipe.ingredients.ifEmpty { listOf("") },
                    instructions = recipe.instructions.ifEmpty { listOf("") },
                    caloriesPerServing = recipe.caloriesPerServing?.toString().orEmpty(),
                    tags = recipe.tags.joinToString(", "),
                    isLoading = false
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.localizedMessage ?: "Failed to load recipe"
                    )
                }
            }
        }
    }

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
                error = null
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

    fun updateRecipe(onSuccess: () -> Unit) {
        val remoteId = recipeRemoteId ?: return
        val state = _uiState.value

        if (state.name.isBlank()) {
            _uiState.update {
                it.copy(nameError = "Recipe name is required")
            }
            return
        }

        if (state.ingredients.none { it.isNotBlank() }) {
            _uiState.update {
                it.copy(ingredientsError = "Add at least one ingredient")
            }
            return
        }

        if (state.instructions.none { it.isNotBlank() }) {
            _uiState.update {
                it.copy(instructionsError = "Add at least one instruction")
            }
            return
        }

        val calories = state.caloriesPerServing.toDoubleOrNull()

        if (state.caloriesPerServing.isNotBlank() &&
            (calories == null || calories < 0)
        ) {
            _uiState.update {
                it.copy(caloriesError = "Enter a valid calorie value")
            }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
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

                recipeRepository.updateRecipe(remoteId, entity)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        successMessage = "Recipe updated successfully"
                    )
                }

                onSuccess()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Failed to update recipe", e)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.localizedMessage ?: "Failed to update recipe"
                    )
                }
            }
        }
    }
}