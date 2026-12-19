package com.example.foodguru.presentation.profile

import com.example.foodguru.domain.model.User

data class ProfileUiState(
    val user: User? = null,
    val isLoading: Boolean = true
)