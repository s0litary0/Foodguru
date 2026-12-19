package com.example.foodguru.presentation.recipes.create

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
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

    CreateRecipeScreen(
        uiState = uiState,
        onImageClick = {
            photoPickerLauncher.launch(
                PickVisualMediaRequest(
                    ActivityResultContracts.PickVisualMedia.ImageOnly
                )
            )
        },
        onNameChange = { viewModel.updateName(it) },
        onCuisineChange = { viewModel.updateCuisine(it) },
        onDifficultyChange = { viewModel.updateDifficulty(it) },

        onBackClick = {
            showConfirm = true
        },

        onSubmitClick = {
            viewModel.saveRecipe(
                onSuccess = onBackClick
            )
        },

        onIngredientsChange = {
            viewModel.updateIngredients(it)
        },
        onAddIngredient = {
            viewModel.addIngredient()
        },
        onInstructionsChange = {
            viewModel.updateInstructions(it)
        },
        onAddInstruction = {
            viewModel.addInstruction()
        },
        onCaloriesChange = {
            viewModel.updateCalories(it)
        },
        modifier = modifier
    )

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = {
                showConfirm = false
            },
            shape = MaterialTheme.shapes.extraLarge,
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            title = {
                Text("Leave recipe creation?")
            },
            text = {
                Text("Your unsaved recipe will be lost. Are you sure you want to leave?")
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
