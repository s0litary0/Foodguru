package com.example.foodguru.domain.usecase.recipe

import com.example.foodguru.domain.repository.RecipeRepository
import javax.inject.Inject


class GetRecipesUseCase @Inject constructor(
    private val recipeRepository: RecipeRepository
) {
    operator fun invoke() = recipeRepository.observeAllRecipes()
}