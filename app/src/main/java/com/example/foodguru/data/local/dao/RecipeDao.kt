package com.example.foodguru.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.example.foodguru.data.local.entities.RecipeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {

    @Query("SELECT * FROM recipes")
    fun observeAllRecipes(): Flow<List<RecipeEntity>>

    @Query("SELECT * FROM recipes WHERE difficulty = :difficulty")
    fun observeRecipesByDifficulty(
        difficulty: String
    ): Flow<List<RecipeEntity>>

    @Query("SELECT * FROM recipes WHERE id = :id LIMIT 1")
    suspend fun getRecipeById(id: Long): RecipeEntity

    @Query("SELECT * FROM recipes WHERE remote_id = :remoteId LIMIT 1")
    suspend fun getRecipeByRemoteId(remoteId: String): RecipeEntity?


    @Query("SELECT * FROM recipes WHERE user_id = :userId")
    suspend fun getMyRecipes(userId: String): List<RecipeEntity>

    @Query("SELECT * FROM recipes WHERE user_id = :userId")
    fun observeMyRecipes(userId: String): Flow<List<RecipeEntity>>

    @Query("SELECT * FROM recipes")
    suspend fun getAllRecipes(): List<RecipeEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllRecipes(recipes: List<RecipeEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipe(recipe: RecipeEntity): Long

    @Update
    suspend fun updateRecipe(recipe: RecipeEntity): Int

    @Delete
    suspend fun deleteRecipe(recipe: RecipeEntity): Int

    @Query("DELETE FROM recipes WHERE remote_id = :remoteId")
    suspend fun deleteRecipeByRemoteId(remoteId: String)

    @Query("""
    DELETE FROM recipes
    WHERE source = 'FIRESTORE'
    AND remote_id NOT IN (:remoteIds)
""")
    suspend fun deleteMissingFirestoreRecipes(remoteIds: List<String>)

    @Query("DELETE FROM recipes WHERE source = 'FIRESTORE'")
    suspend fun deleteAllFirestoreRecipes()

    @Query("SELECT COUNT(*) FROM recipes")
    suspend fun count(): Int
}