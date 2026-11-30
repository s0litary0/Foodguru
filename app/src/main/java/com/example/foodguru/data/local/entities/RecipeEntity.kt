package com.example.foodguru.data.local.entities

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey
import com.example.foodguru.data.enums.RecipeSource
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
    val ingredients: List<String>,
    val instructions: List<String>,

    @ColumnInfo(name = "prep_time_minutes")
    val prepTimeMinutes: Long,

    @ColumnInfo(name = "cook_time_minutes")
    val cookTimeMinutes: Long,

    val servings: Long,
    val difficulty: String,
    val cuisine: String,

    @ColumnInfo(name = "calories_per_serving")
    val caloriesPerServing: Long,

    val tags: List<String>,

    @ColumnInfo(name = "user_id")
    val userId: Long? = null,

    val image: String?,
    val rating: Double,
    @ColumnInfo(name = "review_count")
    val reviewCount: Long,

    @ColumnInfo(name = "meal_type")
    val mealType: List<String>,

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