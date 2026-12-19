package com.example.foodguru.domain.repository

import com.example.foodguru.data.local.entities.RecipeEntity
import com.example.foodguru.domain.model.Recipe
import com.example.foodguru.presentation.recipes.search.Tag
import kotlinx.coroutines.flow.Flow


//r4 interface
interface RecipeRepository {

    suspend fun refreshRecipes(): Result<Unit>
    suspend fun refreshRecipesIfEmpty()
    fun observeAllRecipes(): Flow<List<Recipe>>
    fun observeAllTags(): Flow<List<Tag>>
    suspend fun getRecipeOfTheDay(): Recipe?
    suspend fun getTags(): List<Tag>
    suspend fun getRecipeById(id: Long): Recipe
    suspend fun insertRecipe(recipe: RecipeEntity): Long
    suspend fun createRecipe(recipe: RecipeEntity)

    suspend fun deleteRecipe(remoteId: String)
    suspend fun getMyRecipes(): List<Recipe>

    suspend fun getRecipeByRemoteId(remoteId: String): Recipe?

    suspend fun updateRecipe(remoteId: String, recipe: RecipeEntity)
}