package com.example.foodguru.presentation.recipes.edit

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun EditRecipeRoute(
    remoteId: String,
    onBackClick: () -> Unit,
    onEditSuccess: () -> Unit,
    viewModel: EditRecipeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    var showConfirm by remember {
        mutableStateOf(false)
    }

    BackHandler {
        showConfirm = true
    }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.let {
            viewModel.updateImageUri(it.toString())
        }
    }

    LaunchedEffect(remoteId) {
        viewModel.loadRecipe(remoteId)
    }

    EditRecipeScreen(
        uiState = uiState,
        onNameChange = viewModel::updateName,
        onCuisineChange = viewModel::updateCuisine,
        onDifficultyChange = viewModel::updateDifficulty,
        onImageClick = {
            photoPickerLauncher.launch(
                PickVisualMediaRequest(
                    ActivityResultContracts.PickVisualMedia.ImageOnly
                )
            )
        },
        onIngredientsChange = viewModel::updateIngredients,
        onAddIngredient = viewModel::addIngredient,
        onInstructionsChange = viewModel::updateInstructions,
        onAddInstruction = viewModel::addInstruction,
        onCaloriesChange = viewModel::updateCalories,
        onSubmitClick = {
            viewModel.updateRecipe(onSuccess = onEditSuccess)
        }
    )

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = {
                showConfirm = false
            },
            shape = MaterialTheme.shapes.extraLarge,
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            title = {
                Text("Leave recipe editing?")
            },
            text = {
                Text("Your recipe changes will be lost. Are you sure you want to leave?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showConfirm = false
                        onBackClick()
                    },
                    colors = androidx.compose.material3.ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Leave")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showConfirm = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}