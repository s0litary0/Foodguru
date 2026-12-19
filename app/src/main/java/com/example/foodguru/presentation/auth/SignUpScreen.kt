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
fun SignUpScreen(
    isLoading: Boolean,
    error: String?,
    onSignUp: (String, String) -> Unit,
    onLoginClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }

    val passwordsMismatch = confirmPassword.isNotEmpty() && password != confirmPassword
    val canSubmit = !isLoading &&
            email.isNotBlank() &&
            password.isNotBlank() &&
            confirmPassword.isNotBlank() &&
            !passwordsMismatch
    val submit = { if (canSubmit) onSignUp(email, password) }

    AuthLayout(modifier = modifier) {
        AuthHeader(
            title = "Create account",
            subtitle = "Join FoodGuru and save your favorite recipes"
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
                isPassword = true
            )

            AuthTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = "Confirm password",
                leadingIcon = PasswordIcon,
                enabled = !isLoading,
                isPassword = true,
                imeAction = ImeAction.Done,
                errorText = if (passwordsMismatch) "Passwords don't match" else null,
                onImeAction = { submit() }
            )
        }

        if (error != null) {
            Spacer(modifier = Modifier.height(12.dp))
            AuthErrorBanner(text = error)
        }

        Spacer(modifier = Modifier.height(20.dp))

        AuthPrimaryButton(
            text = "Sign up",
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
                text = "Already have an account?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            TextButton(onClick = onLoginClick) {
                Text("Log in")
            }
        }
    }
}