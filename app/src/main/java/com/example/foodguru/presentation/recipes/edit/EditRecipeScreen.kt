package com.example.foodguru.presentation.recipes.edit

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.foodguru.presentation.recipes.create.CreateRecipeUiState
import com.example.foodguru.presentation.recipes.create.components.RecipeCreationForm
import com.example.foodguru.presentation.shared.ScreenLayout

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditRecipeScreen(
    uiState: CreateRecipeUiState,
    onNameChange: (String) -> Unit,
    onCuisineChange: (String) -> Unit,
    onDifficultyChange: (String) -> Unit,
    onSubmitClick: () -> Unit,
    onImageClick: () -> Unit,
    onIngredientsChange: (List<String>) -> Unit,
    onAddIngredient: () -> Unit,
    onInstructionsChange: (List<String>) -> Unit,
    onAddInstruction: () -> Unit,
    onCaloriesChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    ScreenLayout {
        RecipeCreationForm(
            uiState = uiState,
            onNameChange = onNameChange,
            onCuisineChange = onCuisineChange,
            onDifficultyChange = onDifficultyChange,
            onImageClick = onImageClick,
            onIngredientsChange = onIngredientsChange,
            onAddIngredient = onAddIngredient,
            onInstructionsChange = onInstructionsChange,
            onAddInstruction = onAddInstruction,
            onCaloriesChange = onCaloriesChange,
            onSubmitClick = onSubmitClick,
            modifier = modifier,
            submitButtonText = "Update recipe"
        )
    }
}