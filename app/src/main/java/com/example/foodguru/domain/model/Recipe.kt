package com.example.foodguru.domain.model

import com.example.foodguru.data.local.entities.RecipeEntity


data class Recipe(
    val id: Long,
    val remoteId: String,
    val name: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val prepTimeMinutes: Long?,
    val cookTimeMinutes: Long?,
    val servings: Long?,
    val difficulty: String,
    val cuisine: String?,
    val caloriesPerServing: Double?,
    val tags: List<String>,
    val userId: String?,
    val image: String?,
    val rating: Double?,
    val reviewCount: Long,
    val mealType: List<String>?,
)

fun Recipe.asEntity(): RecipeEntity = RecipeEntity(
    name = name,
    remoteId = remoteId,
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

