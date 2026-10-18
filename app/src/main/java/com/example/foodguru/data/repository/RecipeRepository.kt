package com.example.foodguru.data.repository

import com.example.foodguru.core.database.entities.asExternalModel
import com.example.foodguru.data.local.RecipeLocalDataSource
import com.example.foodguru.data.model.Recipe
import com.example.foodguru.data.model.asEntity
import com.example.foodguru.data.recipes
import com.example.foodguru.features.search.Tag
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject
import kotlin.collections.map


class RecipeRepository @Inject constructor (
    private val localDataSource: RecipeLocalDataSource
) {

    suspend fun refreshRecipesIfEmpty() {
        if (localDataSource.count() == 0) {
            localDataSource.insertAllRecipes(recipes.map { recipe -> recipe.asEntity() })
        }
    }

    fun observeAllRecipes(): Flow<List<Recipe>> =
        localDataSource.observeAllRecipes().map { list -> list.map { it.asExternalModel() } }

    fun observeAllTags(): Flow<List<Tag>> =
        observeAllRecipes().map { recipe ->
            recipes
                .flatMap {
                        recipe -> recipe.tags
                }
                .distinct()
                .map {
                        tag -> Tag(tag)
                }
        }

    suspend fun getRecipeOfTheDay(): Recipe? {
        val recipes = localDataSource.getAllRecipes()
        if (recipes.isEmpty()) {
            return null
        }
        val dayIndex = LocalDate.now().dayOfYear % recipes.size
        return recipes[dayIndex].asExternalModel()
    }

    suspend fun getTags(): List<Tag> {
        val recipes = localDataSource.getAllRecipes()
        return recipes
            .map { recipeEntity ->
                recipeEntity.asExternalModel()
            }
            .flatMap {
                recipe -> recipe.tags
            }
            .distinct()
            .map {
                tag -> Tag(tag)
            }
    }

    suspend fun getRecipeById(id: Long): Recipe {
        return localDataSource.getRecipeById(id).asExternalModel()
    }

}