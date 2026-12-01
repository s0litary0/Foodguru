package com.example.foodguru.ui.recipes.create.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.foodguru.R
import com.example.foodguru.ui.recipes.create.CreateRecipeUiState
import com.example.foodguru.ui.shared.ImagePicker

@Composable
fun RecipeCreationForm(
    uiState: CreateRecipeUiState,
    onNameChange: (String) -> Unit,
    onCuisineChange: (String) -> Unit,
    onDifficultyChange: (String) -> Unit,
    onImageClick: () -> Unit,
    onIngredientsChange: (List<String>) -> Unit,
    onAddIngredient: () -> Unit,
    onInstructionsChange: (List<String>) -> Unit,
    onAddInstruction: () -> Unit,
    onCaloriesChange: (String) -> Unit,
    onSubmitClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.verticalScroll(rememberScrollState())
    ) {
        OutlinedTextField(
            value = uiState.name,
            onValueChange = onNameChange,
            label = { Text(stringResource(R.string.recipe_name)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = uiState.cuisine,
            onValueChange = onCuisineChange,
            label = { Text("Cuisine") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Easy", "Medium", "Hard").forEach { difficulty ->
                FilterChip(
                    selected = uiState.difficulty == difficulty,
                    onClick = { onDifficultyChange(difficulty) },
                    label = { Text(difficulty) }
                )
            }
        }

        ImagePicker(
            imageUri = uiState.imageUri,
            onImageClick = onImageClick
        )

        // Ingredients
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Ingredients")

            uiState.ingredients.forEachIndexed { index, ingredient ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = ingredient,
                        onValueChange = { newValue ->
                            onIngredientsChange(
                                uiState.ingredients.toMutableList().apply {
                                    this[index] = newValue
                                }
                            )
                        },
                        label = { Text("Ingredient ${index + 1}") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )

                    TextButton(
                        onClick = {
                            onIngredientsChange(
                                uiState.ingredients.toMutableList().apply {
                                    removeAt(index)
                                }
                            )
                        }
                    ) {
                        Text("Remove")
                    }
                }
            }

            TextButton(
                onClick = onAddIngredient,
                modifier = Modifier.padding(start = 4.dp)
            ) {
                Text("+ Add ingredient")
            }
        }

        // Instructions
        // Instructions
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Instructions")

            uiState.instructions.forEachIndexed { index, instruction ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = instruction,
                        onValueChange = { newValue ->
                            onInstructionsChange(
                                uiState.instructions.toMutableList().apply {
                                    this[index] = newValue
                                }
                            )
                        },
                        label = { Text("Step ${index + 1}") },
                        modifier = Modifier.weight(1f),
                        minLines = 2
                    )

                    TextButton(
                        onClick = {
                            onInstructionsChange(
                                uiState.instructions.toMutableList().apply {
                                    removeAt(index)
                                }
                            )
                        }
                    ) {
                        Text("Remove")
                    }
                }
            }

            TextButton(
                onClick = onAddInstruction,
                modifier = Modifier.padding(start = 4.dp)
            ) {
                Text("+ Add step")
            }
        }

        // Calories
        OutlinedTextField(
            value = uiState.caloriesPerServing,
            onValueChange = onCaloriesChange,
            label = { Text("Calories per serving") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            )
        )

        // Save
        Button(
            onClick = onSubmitClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Save recipe")
        }
    }
}