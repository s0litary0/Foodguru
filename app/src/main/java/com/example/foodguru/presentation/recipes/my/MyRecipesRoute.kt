package com.example.foodguru.presentation.recipes.my

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle


@Composable
fun MyRecipesRoute(
    modifier: Modifier = Modifier,
    onRecipeClick: (Long) -> Unit,
    viewModel: MyRecipesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        viewModel.loadMyRecipes()
    }

    LifecycleEventEffect(Lifecycle.Event.ON_PAUSE) {
        viewModel.clearRecipes()
    }

    MyRecipesScreen(
        modifier = modifier,
        uiState = uiState,
        onRecipeClick = onRecipeClick,
        onRecipeDelete = { remoteId -> viewModel.deleteMyRecipe(remoteId) },
        onRetryClick = viewModel::loadMyRecipes
    )
}