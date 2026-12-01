package com.example.foodguru.ui.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodguru.ui.shared.ScreenLayout

@Composable
fun ProfileRoute(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ScreenLayout(
        modifier = modifier
    ) {
        ProfileScreen(
            user = uiState.user,
            isLoading = uiState.isLoading,
            onSignOut = {
                viewModel.signOut()
            },
            onEnableNotification = {
                viewModel.saveFcmToken()
            }
        )
    }
}