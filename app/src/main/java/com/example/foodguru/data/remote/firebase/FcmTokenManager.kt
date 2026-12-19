package com.example.foodguru.data.remote.firebase

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FcmTokenManager @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {

    suspend fun saveCurrentToken() {
        val uid = auth.currentUser?.uid ?: return

        val token = FirebaseMessaging.getInstance().token.await()

        firestore.collection("users")
            .document(uid)
            .set(
                mapOf("fcmToken" to token),
                SetOptions.merge()
            )
            .await()
    }
}