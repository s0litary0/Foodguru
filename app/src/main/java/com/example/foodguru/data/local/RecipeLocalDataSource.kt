package com.example.foodguru.data.local

import android.util.Log
import com.example.foodguru.data.local.dao.RecipeDao
import com.example.foodguru.data.local.entities.RecipeEntity
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow


class RecipeLocalDataSource(
    private val recipeDao: RecipeDao,
    private val firebaseAuth: FirebaseAuth
) {
    fun observeAllRecipes(): Flow<List<RecipeEntity>> {
        return recipeDao.observeAllRecipes()
    }

    suspend fun getAllRecipes(): List<RecipeEntity> {
        return recipeDao.getAllRecipes()
    }

    suspend fun count(): Int {
        return recipeDao.count()
    }

    suspend fun insertAllRecipes(
        recipes: List<RecipeEntity>
    ) {
        recipes.forEach { recipe ->
            val existing = recipe.remoteId?.let {
                recipeDao.getRecipeByRemoteId(it)
            }

            val entity = if (existing != null) {
                recipe.copy(id = existing.id)
            } else {
                recipe.copy(id = 0)
            }

            recipeDao.insertRecipe(entity)
        }
    }

    suspend fun getRecipeById(id: Long): RecipeEntity {
        return recipeDao.getRecipeById(id)
    }

    suspend fun insertRecipe(recipe: RecipeEntity): Long {
        return recipeDao.insertRecipe(recipe)
    }

    suspend fun updateRecipe(recipe: RecipeEntity): Int {
        return recipeDao.updateRecipe(recipe)
    }

    suspend fun getRecipeByRemoteId(remoteId: String): RecipeEntity? {
        return recipeDao.getRecipeByRemoteId(remoteId = remoteId)
    }

    suspend fun getMyRecipes(): List<RecipeEntity> {
        val userId = firebaseAuth.currentUser?.uid
            ?: return emptyList()

        Log.d("getMyRecipes", userId)

        return recipeDao.getMyRecipes(userId)
    }

    suspend fun deleteRecipeByRemoteId(remoteId: String) {
        recipeDao.deleteRecipeByRemoteId(remoteId = remoteId)
    }

    suspend fun deleteMissingFirestoreRecipes(
        remoteIds: List<String>
    ) {
        if (remoteIds.isNotEmpty()) {
            recipeDao.deleteMissingFirestoreRecipes(remoteIds)
        } else {
            recipeDao.deleteAllFirestoreRecipes()
        }
    }
}


