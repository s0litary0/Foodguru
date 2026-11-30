package com.example.foodguru.ui.home

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foodguru.domain.model.Recipe
import com.example.foodguru.ui.home.components.RecipeOfTheDay


@Composable
fun HomeScreen(
    recipeOfTheDay: Recipe,
    onRecipeClick: (Long) -> Unit,
    onCreateRecipeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    RecipeOfTheDay(
        recipeId = recipeOfTheDay.id,
        title = recipeOfTheDay.name,
        image = recipeOfTheDay.image,
        onClick = onRecipeClick,
        modifier = modifier
    )
}