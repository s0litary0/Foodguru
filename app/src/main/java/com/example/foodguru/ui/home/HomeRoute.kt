package com.example.foodguru.ui.home

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodguru.ui.shared.AppLoader
import com.example.foodguru.ui.shared.ScreenLayout

@Composable
fun HomeRoute(
    onRecipeClick: (Long) -> Unit,
    onCreateRecipeClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ScreenLayout(
        modifier = modifier,
    ) {
        when (val state = uiState) {
            is HomeUiState.Loading -> {
                AppLoader()
            }

            is HomeUiState.Error -> {
                Text(text = state.message ?: "Unknown error")
            }

            is HomeUiState.Empty -> {
                Text(text = state.message ?: "Unknown error")
            }

            is HomeUiState.Success -> {
                HomeScreen(
                    recipeOfTheDay = state.recipeOfTheDay,
                    onRecipeClick = onRecipeClick,
                    onCreateRecipeClick = onCreateRecipeClick
                )
            }
        }
    }
}