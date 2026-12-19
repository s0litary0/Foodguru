package com.example.foodguru.data.remote.firebase

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseStorageDataSource @Inject constructor(
    private val storage: FirebaseStorage
) {
    suspend fun uploadRecipeImage(
        recipeId: String,
        imageUri: Uri
    ): String {
        val imageRef = storage.reference
            .child("recipes/$recipeId/cover.jpg")

        imageRef.putFile(imageUri).await()

        return imageRef.downloadUrl.await().toString()
    }
}