package com.example.foodguru.data.remote.services

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class PushService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)

        saveToken(token)
    }

    private fun saveToken(token: String) {
        val uid = FirebaseAuth.getInstance()
            .currentUser?.uid ?: return

        FirebaseFirestore.getInstance()
            .collection("users")
            .document(uid)
            .set(
                mapOf("fcmToken" to token),
                SetOptions.merge()
            )
            .addOnFailureListener {
                Log.e("PushService", "Failed to save FCM token", it)
            }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)

        val title = message.notification?.title
            ?: message.data["title"]
            ?: return

        val body = message.notification?.body
            ?: message.data["body"].orEmpty()

        showNotification(
            context = this,
            title = title,
            body = body
        )
    }
}