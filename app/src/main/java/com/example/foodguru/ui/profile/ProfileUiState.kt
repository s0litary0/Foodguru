package com.example.foodguru.ui.profile

import com.example.foodguru.domain.model.User

data class ProfileUiState(
    val user: User? = null,
    val isLoading: Boolean = true
)