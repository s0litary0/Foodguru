package com.example.foodguru.data.remote.firebase

import com.example.foodguru.data.remote.models.FirestoreRecipe
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObject
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class FirestoreRecipeDataSource @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth
) {
    private fun recipes() = firestore
        .collection("users")
        .document(checkNotNull(auth.currentUser).uid)
        .collection("recipes")

    suspend fun addRecipe(recipe: FirestoreRecipe): String {
        val document = recipes().add(recipe).await()
        return document.id
    }

    suspend fun deleteRecipe(id: String) {
        recipes().document(id).delete().await()
    }

    suspend fun getRecipes(): List<FirestoreRecipe> {
        return recipes()
            .get()
            .await()
            .toObjects(FirestoreRecipe::class.java)
    }

    suspend fun getMyRecipes(): List<FirestoreRecipe> {
        return recipes()
            .get()
            .await()
            .documents
            .mapNotNull { it.toObject<FirestoreRecipe>() }
    }

    suspend fun updateRecipe(
        remoteId: String,
        recipe: FirestoreRecipe
    ) {
        recipes()
            .document(remoteId)
            .set(recipe)
            .await()
    }
}