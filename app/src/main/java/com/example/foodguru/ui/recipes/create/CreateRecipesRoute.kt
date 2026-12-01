package com.example.foodguru.ui.recipes.create

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun CreateRecipeRoute(
    onBackClick: () -> Unit,
    viewModel: CreateRecipeViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.let {
            viewModel.updateImageUri(it.toString())
        }
    }

    CreateRecipeScreen(
        uiState = uiState,
        onImageClick = {
            photoPickerLauncher.launch(
                PickVisualMediaRequest(
                    ActivityResultContracts.PickVisualMedia.ImageOnly
                )
            )
        },
        onNameChange = { name -> viewModel.updateName(name) },
        onCuisineChange = { cuisine -> viewModel.updateCuisine(cuisine) },
        onDifficultyChange = { difficulty -> viewModel.updateDifficulty(difficulty) },
        onSubmitClick = { viewModel.saveRecipe(onSuccess = onBackClick) },
        onIngredientsChange = { ingredients -> viewModel.updateIngredients(ingredients) },
        onAddIngredient = { viewModel.addIngredient()},
        onInstructionsChange = { instructions -> viewModel.updateInstructions(instructions)},
        onAddInstruction = { viewModel.addInstruction() },
        onCaloriesChange = { calories -> viewModel.updateCalories(calories)},
        modifier = modifier,
    )
}