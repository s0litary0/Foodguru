package com.example.foodguru.presentation.recipes.create

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.foodguru.presentation.recipes.create.components.RecipeCreationForm

import com.example.foodguru.presentation.shared.ScreenLayout

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateRecipeScreen(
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
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ScreenLayout {
        RecipeCreationForm(
            uiState = uiState,
            onNameChange = onNameChange,
            onCuisineChange = onCuisineChange,
            onDifficultyChange = onDifficultyChange,
            onImageClick = onImageClick,
            onSubmitClick = onSubmitClick,
            onIngredientsChange = onIngredientsChange,
            onAddIngredient = onAddIngredient,
            onInstructionsChange = onInstructionsChange,
            onAddInstruction = onAddInstruction,
            onCaloriesChange = onCaloriesChange,
            modifier = modifier,
        )
    }
}