package com.example.foodguru.data.repository

import com.example.foodguru.data.local.entities.asExternalModel
import com.example.foodguru.data.local.RecipeLocalDataSource
import com.example.foodguru.data.local.entities.RecipeEntity
import com.example.foodguru.data.local.entities.toFirestoreModel
import com.example.foodguru.data.remote.FirestoreRecipeDataSource
import com.example.foodguru.domain.model.Recipe
import com.example.foodguru.data.remote.RecipeNetworkDataSource
import com.example.foodguru.data.remote.models.FirestoreRecipe
import com.example.foodguru.data.remote.models.asEntity
import com.example.foodguru.domain.repository.RecipeRepository
import com.example.foodguru.ui.recipes.search.Tag
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject
import kotlin.collections.map

//data
//r4 implementation
class RecipeRepositoryImpl @Inject constructor (
    private val localDataSource: RecipeLocalDataSource,
    private val remoteDataSource: RecipeNetworkDataSource,
    private val firestoreDataSource: FirestoreRecipeDataSource
): RecipeRepository {

//    override suspend fun refreshRecipes(): Result<Unit> {
////        return Result.success(Unit)
//        try {
//            //R1
//            val remote = remoteDataSource.fetchRecipes()
//            localDataSource.insertAllRecipes(
//                remote.map { recipe ->
//                    recipe.asEntity()
//                }
//            )
//            return Result.success(Unit)
//        } catch (e: CancellationException) {
//            throw e
//        } catch (e: Exception) {
//            return Result.failure(e)
//        }
//    }

    override suspend fun refreshRecipes(): Result<Unit> {
        return try {
            // Fetch API recipes
            val apiRecipes = remoteDataSource.fetchRecipes()

            // Fetch Firestore recipes
            val firestoreRecipes = firestoreDataSource.getRecipes()

            // Convert both to Room entities
            val entities = apiRecipes.map { it.asEntity() } +
                    firestoreRecipes.map { it.asEntity() }

            // Save everything locally
            localDataSource.insertAllRecipes(entities)

            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    //R3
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
                .flatMap { recipe -> recipe.tags ?: emptyList()}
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
        firestoreDataSource.addRecipe(recipe.toFirestoreModel())
        return localDataSource.insertRecipe(recipe)
    }

}