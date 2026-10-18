package com.example.foodguru.data.local

import com.example.foodguru.core.database.dao.RecipeDao
import com.example.foodguru.core.database.entities.RecipeEntity
import kotlinx.coroutines.flow.Flow


class RecipeLocalDataSource(
    private val recipeDao: RecipeDao
) {
    private fun observeAllRecipes(): Flow<List<RecipeEntity>> {
        return recipeDao.observeAllRecipes()
    }
}


