package com.example.foodguru.presentation.auth

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodguru.presentation.shared.ScreenLayout

@Composable
fun AuthRoute(
    onLoginSuccess: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var showSignUp by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.user) {
        if (uiState.user != null) {
            onLoginSuccess()
        }
    }

    ScreenLayout(
        modifier = modifier
    ) {
        if (showSignUp) {
            SignUpScreen(
                isLoading = uiState.isLoading,
                error = uiState.error,
                onSignUp = { email, password ->
                    viewModel.signUp(email, password)
                },
                onLoginClick = {
                    showSignUp = false
                },
                modifier = modifier
            )
        } else {
            LoginScreen(
                isLoading = uiState.isLoading,
                error = uiState.error,
                onLogin = { email, password ->
                    viewModel.signIn(email, password)
                },
                onSignUpClick = {
                    showSignUp = true
                },
                modifier = modifier
            )
        }
    }
}