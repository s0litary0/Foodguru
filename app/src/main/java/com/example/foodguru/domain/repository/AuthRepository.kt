package com.example.foodguru.domain.repository

import com.example.foodguru.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun signIn(
        email: String,
        password: String
    ): User

    suspend fun signUp(
        email: String,
        password: String
    ): User

    fun signOut()

    fun getCurrentUser(): User?

    fun observeAuthState(): Flow<User?>
}