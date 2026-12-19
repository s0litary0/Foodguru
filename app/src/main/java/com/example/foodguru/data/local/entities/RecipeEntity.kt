package com.example.foodguru.data.local.entities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey
import com.example.foodguru.domain.model.RecipeSource
import com.example.foodguru.data.remote.models.FirestoreRecipe
import com.example.foodguru.domain.model.Recipe
import kotlinx.serialization.Serializable


fun RecipeEntity.asExternalModel() = Recipe(
    id,
    remoteId ?: "",
    name,
    ingredients,
    instructions,
    prepTimeMinutes,
    cookTimeMinutes,
    servings,
    difficulty,
    cuisine,
    caloriesPerServing,
    tags,
    userId,
    image,
    rating,
    reviewCount,
    mealType
)
@Serializable
@Entity(
    tableName = "recipes",
    indices = [
        Index(value = ["remote_id"], unique = true)
    ]
)
data class RecipeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "remote_id")
    val remoteId: String? = null,

    val name: String,

    @ColumnInfo(defaultValue = "'[]'")
    val ingredients: List<String> = emptyList(),

    @ColumnInfo(defaultValue = "'[]'")
    val instructions: List<String> = emptyList(),

    @ColumnInfo(name = "prep_time_minutes")
    val prepTimeMinutes: Long? = null,

    @ColumnInfo(name = "cook_time_minutes")
    val cookTimeMinutes: Long? = null,

    val servings: Long? = null,

    val difficulty: String = "Easy",

    val cuisine: String? = null,

    @ColumnInfo(name = "calories_per_serving")
    val caloriesPerServing: Double? = null,

    @ColumnInfo(defaultValue = "'[]'")
    val tags: List<String> = emptyList(),

    @ColumnInfo(name = "user_id", defaultValue = "")
    val userId: String? = "",

    val image: String? = null,

    val rating: Double? = null,

    @ColumnInfo(name = "review_count", defaultValue = "0")
    val reviewCount: Long = 0,

    @ColumnInfo(name = "meal_type", defaultValue = "'[]'")
    val mealType: List<String>? = emptyList(),

    val source: RecipeSource = RecipeSource.LOCAL
)

fun RecipeEntity.toFirestoreModel() = FirestoreRecipe(
    name = name,
    ingredients = ingredients,
    instructions = instructions,
    cuisine = cuisine,
    difficulty = difficulty,
    image = image,
    caloriesPerServing = caloriesPerServing,
    tags = tags,
    ownerId = userId ?: ""
)