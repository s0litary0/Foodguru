package com.example.foodguru.domain.model

sealed interface AuthStatus {

    data object Loading : AuthStatus

    data object Unauthenticated : AuthStatus

    data class Authenticated(
        val user: User
    ) : AuthStatus
}