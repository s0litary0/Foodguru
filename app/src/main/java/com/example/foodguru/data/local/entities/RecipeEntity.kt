package com.example.foodguru.data.local.entities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey
import com.example.foodguru.data.enums.RecipeSource
import com.example.foodguru.data.remote.models.FirestoreRecipe
import com.example.foodguru.domain.model.Recipe
import kotlinx.serialization.Serializable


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
    val ingredients: List<String>,

    @ColumnInfo(defaultValue = "'[]'")
    val instructions: List<String>,

    @ColumnInfo(name = "prep_time_minutes")
    val prepTimeMinutes: Long?,

    @ColumnInfo(name = "cook_time_minutes")
    val cookTimeMinutes: Long?,

    val servings: Long?,
    val difficulty: String,
    val cuisine: String?,

    @ColumnInfo(name = "calories_per_serving")
    val caloriesPerServing: Long?,

    @ColumnInfo(defaultValue = "'[]'")
    val tags: List<String>,

    @ColumnInfo(name = "user_id", defaultValue = "")
    val userId: String,

    val image: String?,

    val rating: Double?,
    @ColumnInfo(name = "review_count", defaultValue = "0")
    val reviewCount: Long,

    @ColumnInfo(name = "meal_type", defaultValue = "'[]'")
    val mealType: List<String>?,

    val source: RecipeSource
)
fun RecipeEntity.asExternalModel() = Recipe(
    id,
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

fun RecipeEntity.toFirestoreModel() = FirestoreRecipe(
    name = name,
    ingredients = ingredients,
    instructions = instructions,
    cuisine = cuisine,
    difficulty = difficulty,
    image = image,
    caloriesPerServing = caloriesPerServing?.toLong(),
    tags = tags
)