package com.example.foodguru.data.repository

import com.example.foodguru.data.remote.FcmTokenManager
import com.example.foodguru.data.remote.FirebaseAuthDataSource
import com.example.foodguru.domain.model.User
import com.example.foodguru.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val dataSource: FirebaseAuthDataSource
) : AuthRepository {

    override suspend fun signIn(
        email: String,
        password: String
    ): User {
        return dataSource.signIn(email, password)
    }

    override suspend fun signUp(
        email: String,
        password: String
    ): User {
        return dataSource.signUp(email, password)
    }

    override fun signOut() {
        dataSource.signOut()
    }

    override fun getCurrentUser(): User? {
        return dataSource.getCurrentUser()
    }

    override fun observeAuthState(): Flow<User?> {
        return dataSource.observeAuthState()
    }
}