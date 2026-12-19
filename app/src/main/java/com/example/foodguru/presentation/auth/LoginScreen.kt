package com.example.foodguru.presentation.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.foodguru.presentation.auth.components.AuthCard
import com.example.foodguru.presentation.auth.components.AuthErrorBanner
import com.example.foodguru.presentation.auth.components.AuthHeader
import com.example.foodguru.presentation.auth.components.AuthLayout
import com.example.foodguru.presentation.auth.components.AuthPrimaryButton
import com.example.foodguru.presentation.auth.components.AuthTextField
import com.example.foodguru.presentation.auth.components.PasswordIcon

@Composable
fun LoginScreen(
    isLoading: Boolean,
    error: String?,
    onLogin: (String, String) -> Unit,
    onSignUpClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    val canSubmit = !isLoading && email.isNotBlank() && password.isNotBlank()
    val submit = { if (canSubmit) onLogin(email.trim(), password) }

    AuthLayout(modifier = modifier) {
        AuthHeader(
            title = "Welcome back!",
            subtitle = "Sign in to your FoodGuru account"
        )

        AuthCard {
            AuthTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email",
                leadingIcon = Icons.Filled.Email,
                enabled = !isLoading,
                keyboardType = KeyboardType.Email
            )

            AuthTextField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                leadingIcon = PasswordIcon,
                enabled = !isLoading,
                isPassword = true,
                imeAction = ImeAction.Done,
                onImeAction = { submit() }
            )
        }

        if (error != null) {
            Spacer(modifier = Modifier.height(12.dp))
            AuthErrorBanner(text = error)
        }

        Spacer(modifier = Modifier.height(20.dp))

        AuthPrimaryButton(
            text = "Sign In",
            onClick = { submit() },
            enabled = canSubmit,
            isLoading = isLoading
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Don't have an account?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            TextButton(onClick = onSignUpClick) {
                Text("Sign up")
            }
        }
    }
}