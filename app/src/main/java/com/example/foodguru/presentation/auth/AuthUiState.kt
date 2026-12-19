package com.example.foodguru.presentation.auth

import com.example.foodguru.domain.model.User


data class AuthUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null
)