package com.example.foodguru.domain.usecase.recipe

import com.example.foodguru.data.local.entities.RecipeEntity
import com.example.foodguru.domain.repository.RecipeRepository
import javax.inject.Inject

class UpdateRecipeUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository
) {
    suspend operator fun invoke(
        remoteId: String,
        recipe: RecipeEntity
    ) {
        return recipeRepository.updateRecipe(
            remoteId = remoteId,
            recipe = recipe
        )
    }
}