package com.example.foodguru.data.remote.firebase

import com.example.foodguru.domain.model.User
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class FirebaseAuthDataSource @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) {

    suspend fun signIn(
        email: String,
        password: String
    ): User {
        val result = firebaseAuth
            .signInWithEmailAndPassword(email, password)
            .await()

        val firebaseUser = result.user
            ?: throw Exception("User not found")
        return User(
            uid = firebaseUser.uid,
            email = firebaseUser.email
        )
    }

    suspend fun signUp(
        email: String,
        password: String
    ): User {
        val result = firebaseAuth
            .createUserWithEmailAndPassword(email, password)
            .await()

        val firebaseUser = result.user
            ?: throw Exception("User not found")

        return User(
            uid = firebaseUser.uid,
            email = firebaseUser.email
        )
    }

    fun signOut() {
        firebaseAuth.signOut()
    }

    fun getCurrentUser(): User? {
        return firebaseAuth.currentUser?.let {
            User(
                uid = it.uid,
                email = it.email
            )
        }
    }

    fun observeAuthState(): Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            val firebaseUser = auth.currentUser

            trySend(
                firebaseUser?.let {
                    User(
                        uid = it.uid,
                        email = it.email
                    )
                }
            )
        }

        firebaseAuth.addAuthStateListener(listener)

        awaitClose {
            firebaseAuth.removeAuthStateListener(listener)
        }
    }
}