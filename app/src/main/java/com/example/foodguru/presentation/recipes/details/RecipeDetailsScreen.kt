package com.example.foodguru.presentation.recipes.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foodguru.domain.model.Recipe
import com.example.foodguru.presentation.recipes.details.components.RecipeEditButton
import com.example.foodguru.presentation.recipes.details.components.RecipeHeader
import com.example.foodguru.presentation.recipes.details.components.RecipeIngredients
import com.example.foodguru.presentation.recipes.details.components.RecipeInstructions


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailsScreen(
    onSaveClick: () -> Unit,
    onEditClick: (remoteId: String) -> Unit,
    recipe: Recipe,
    userId: String?,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 16.dp)
            ) {
                RecipeHeader(
                    image = recipe.image,
                    title = recipe.name,
                    calories = recipe.caloriesPerServing,
                    difficulty = recipe.difficulty
                )
                RecipeIngredients(
                    ingredients = recipe.ingredients
                )
                RecipeInstructions(
                    instructions = recipe.instructions
                )
            }

            if (recipe.userId == userId) {
                RecipeEditButton(
                    onEditClick = { onEditClick(recipe.remoteId) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                )
            }

        }
    }
}