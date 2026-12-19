package com.example.foodguru.data.remote.models

import com.example.foodguru.domain.model.RecipeSource
import com.example.foodguru.data.local.entities.RecipeEntity
import com.example.foodguru.domain.model.Recipe
import com.google.firebase.firestore.DocumentId


data class FirestoreRecipe(
    @DocumentId
    val id: String = "",
    val ownerId: String = "",
    val name: String = "",
    val ingredients: List<String> = emptyList(),
    val instructions: List<String> = emptyList(),
    val cuisine: String? = null,
    val difficulty: String = "",
    val image: String? = null,
    val caloriesPerServing: Double? = null,
    val tags: List<String> = emptyList()
)

fun FirestoreRecipe.asEntity() = RecipeEntity(
    remoteId = id,
    name = name,
    ingredients = ingredients,
    instructions = instructions,
    prepTimeMinutes = null,
    cookTimeMinutes = null,
    servings = null,
    difficulty = difficulty,
    cuisine = cuisine,
    caloriesPerServing = caloriesPerServing,
    tags = tags,
    userId = ownerId,
    image = image,
    rating = null,
    reviewCount = 0,
    mealType = null,
    source = RecipeSource.FIRESTORE
)
