package com.example.foodguru.domain.usecase.recipe

import com.example.foodguru.domain.repository.RecipeRepository
import javax.inject.Inject


class GetMyRecipesUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository
) {
    suspend operator fun invoke() = recipeRepository.getMyRecipes()
}