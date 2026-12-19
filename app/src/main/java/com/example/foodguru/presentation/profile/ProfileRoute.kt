package com.example.foodguru.presentation.profile

import androidx.activity.compose.BackHandler
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodguru.presentation.shared.ScreenLayout

@Composable
fun ProfileRoute(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var showConfirm by remember {
        mutableStateOf(false)
    }

    BackHandler {
        showConfirm = true
    }

//    ScreenLayout(
//        modifier = modifier
//    ) {
        ProfileScreen(
            user = uiState.user,
            isLoading = uiState.isLoading,
            onSignOut = {
//                viewModel.signOut()
                showConfirm = true
            },
            onEnableNotification = {
                viewModel.saveFcmToken()
            }
        )
//    }
    if (showConfirm) {
        AlertDialog(
            onDismissRequest = {
                showConfirm = false
            },
            shape = MaterialTheme.shapes.extraLarge,
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            title = {
                Text("Are you sure you want to sign out?")
            },
            text = {
                Text("You can login back any time.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showConfirm = false
                        viewModel.signOut()
                    },
                    colors = androidx.compose.material3.ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Sign out")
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