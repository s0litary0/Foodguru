package com.example.foodguru.ui.recipes.create.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
    onSubmitClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        OutlinedTextField(
            value = uiState.name,
            onValueChange = onNameChange,
            label = {
                Text(
                    text = stringResource(R.string.recipe_name)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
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
                    onClick = {
                        onDifficultyChange(difficulty)
                    },
                    label = { Text(difficulty) }
                )
            }
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            ImagePicker(
                imageUri = uiState.imageUri,
                onImageClick = onImageClick
            )
        }

    }

}