package com.example.foodguru.data.repository

import com.example.foodguru.data.local.entities.asExternalModel
import com.example.foodguru.data.local.RecipeLocalDataSource
import com.example.foodguru.data.local.entities.RecipeEntity
import com.example.foodguru.data.local.entities.toFirestoreModel
import com.example.foodguru.data.remote.firebase.FirestoreRecipeDataSource
import com.example.foodguru.domain.model.Recipe
import com.example.foodguru.data.remote.RecipeNetworkDataSource
import com.example.foodguru.data.remote.models.asEntity
import com.example.foodguru.domain.repository.RecipeRepository
import com.example.foodguru.presentation.recipes.search.Tag
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject
import kotlin.collections.map


class RecipeRepositoryImpl @Inject constructor (
    private val localDataSource: RecipeLocalDataSource,
    private val remoteDataSource: RecipeNetworkDataSource,
    private val firestoreDataSource: FirestoreRecipeDataSource
): RecipeRepository {

    override suspend fun refreshRecipes(): Result<Unit> {
        return try {
            val apiRecipes = remoteDataSource.fetchRecipes()
            val firestoreRecipes = firestoreDataSource.getRecipes()

            val apiEntities = apiRecipes.map { it.asEntity() }
            val firestoreEntities = firestoreRecipes.map { it.asEntity() }

            localDataSource.insertAllRecipes(
                apiEntities + firestoreEntities
            )

            val firestoreRemoteIds = firestoreEntities.mapNotNull {
                it.remoteId
            }

            localDataSource.deleteMissingFirestoreRecipes(
                firestoreRemoteIds
            )

            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun refreshRecipesIfEmpty() {
        if (localDataSource.count() == 0) {
            refreshRecipes()
        }
    }

    override fun observeAllRecipes(): Flow<List<Recipe>> =
        localDataSource.observeAllRecipes()
            .map { list -> list.map { it.asExternalModel() } }


    override fun observeAllTags(): Flow<List<Tag>> =
        observeAllRecipes().map { recipes ->
            recipes
                .flatMap { recipe -> recipe.tags }
                .distinct()
                .map { tag -> Tag(tag) }
        }

    override suspend fun getRecipeOfTheDay(): Recipe? {
        val recipes = localDataSource.getAllRecipes()
        if (recipes.isEmpty()) {
            return null
        }
        val dayIndex = LocalDate.now().dayOfYear % recipes.size
        return recipes[dayIndex].asExternalModel()
    }

    override suspend fun getTags(): List<Tag> {
        val recipes = localDataSource.getAllRecipes()
        return recipes
            .map { recipeEntity -> recipeEntity.asExternalModel() }
            .flatMap { recipe -> recipe.tags }
            .distinct()
            .map { tag -> Tag(tag) }
    }

    override suspend fun getRecipeById(id: Long): Recipe {
        return localDataSource.getRecipeById(id).asExternalModel()
    }

    override suspend fun insertRecipe(recipe: RecipeEntity): Long {
        return localDataSource.insertRecipe(recipe)
    }

    override suspend fun createRecipe(recipe: RecipeEntity) {
        val remoteId = firestoreDataSource.addRecipe(recipe.toFirestoreModel())

        val createdRecipe = recipe.copy(
            remoteId = remoteId
        )

        localDataSource.insertRecipe(createdRecipe)
    }

    override suspend fun getMyRecipes(): List<Recipe> {
//        val firestoreRecipes = firestoreDataSource.getMyRecipes()
//
//        firestoreRecipes.forEach { firestoreRecipe ->
//            localDataSource.insertOrUpdate(
//                firestoreRecipe.asEntity()
//            )
//        }

        return localDataSource.getMyRecipes()
            .map { it.asExternalModel() }
    }

    override suspend fun deleteRecipe(remoteId: String) {
        firestoreDataSource.deleteRecipe(remoteId)
        localDataSource.deleteRecipeByRemoteId(remoteId)
    }

    override suspend fun getRecipeByRemoteId(remoteId: String): Recipe? {
        return localDataSource.getRecipeByRemoteId(remoteId)?.asExternalModel()
    }

    override suspend fun updateRecipe(
        remoteId: String,
        recipe: RecipeEntity
    ) {
        try {

            val existingRecipe =
                localDataSource.getRecipeByRemoteId(remoteId)
                    ?: throw Exception("Recipe not found locally")


            val updatedRecipe = recipe.copy(
                id = existingRecipe.id,
                remoteId = remoteId,
                source = existingRecipe.source,
                userId = existingRecipe.userId
            )


            firestoreDataSource.updateRecipe(
                remoteId = remoteId,
                recipe = updatedRecipe.toFirestoreModel()
            )


            localDataSource.updateRecipe(updatedRecipe)

            Result.success(Unit)

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}