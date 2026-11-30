package com.example.foodguru.data.local

import com.example.foodguru.data.local.dao.RecipeDao
import com.example.foodguru.data.local.entities.RecipeEntity
import kotlinx.coroutines.flow.Flow


class RecipeLocalDataSource(
    private val recipeDao: RecipeDao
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

    suspend fun insertAllRecipes(recipes: List<RecipeEntity>): List<Long> {
        return recipeDao.insertAllRecipes(recipes = recipes)
    }

    suspend fun getRecipeById(id: Long): RecipeEntity {
        return recipeDao.getRecipeById(id)
    }

    suspend fun insertRecipe(recipe: RecipeEntity): Long {
        return recipeDao.insertRecipe(recipe)
    }
}


