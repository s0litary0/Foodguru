package com.example.foodguru.ui.home

import android.os.Bundle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodguru.ui.shared.AppLoader
import com.example.foodguru.ui.shared.ScreenLayout
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun HomeRoute(
    onRecipeClick: (Long) -> Unit,
    onCreateRecipeClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val context = LocalContext.current

    val analytics = remember {
        FirebaseAnalytics.getInstance(context)
    }

    LaunchedEffect(Unit) {
        val bundle = Bundle().apply {
            putString(
                FirebaseAnalytics.Param.SCREEN_NAME,
                "home"
            )
        }

        analytics.logEvent(
            FirebaseAnalytics.Event.SCREEN_VIEW,
            bundle
        )
    }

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