package com.example.foodguru.ui.recipes.create

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.foodguru.ui.recipes.create.components.RecipeCreationForm

import com.example.foodguru.ui.shared.ImagePicker
import com.example.foodguru.ui.shared.ScreenLayout

private val PrimaryGreen = Color(0xFF135E4B)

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