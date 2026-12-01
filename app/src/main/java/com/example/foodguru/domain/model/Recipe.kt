package com.example.foodguru.domain.model

import com.example.foodguru.data.enums.RecipeSource
import com.example.foodguru.data.local.entities.RecipeEntity
import com.example.foodguru.data.remote.models.FirestoreRecipe

//domain
data class Recipe(
    val id: Long,
    val name: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val prepTimeMinutes: Long?,
    val cookTimeMinutes: Long?,
    val servings: Long?,
    val difficulty: String,
    val cuisine: String?,
    val caloriesPerServing: Long?,
    val tags: List<String>,
    val userId: String,
    val image: String?,
    val rating: Double?,
    val reviewCount: Long,
    val mealType: List<String>?,
)

fun Recipe.asEntity(): RecipeEntity = RecipeEntity(
    name = name,
    ingredients = ingredients,
    instructions = instructions,
    prepTimeMinutes = prepTimeMinutes,
    cookTimeMinutes = cookTimeMinutes,
    servings = servings,
    difficulty = difficulty,
    cuisine = cuisine,
    caloriesPerServing = caloriesPerServing,
    tags = tags,
    userId = userId,
    image = image,
    rating = rating,
    reviewCount = reviewCount,
    mealType = mealType,
    source = RecipeSource.LOCAL
)

