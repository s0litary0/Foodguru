package com.example.foodguru.data.local

import androidx.room3.ColumnTypeConverter
import com.example.foodguru.domain.model.RecipeSource
import kotlinx.serialization.json.Json


class Converters {
    private val jsonFormat = Json { ignoreUnknownKeys = true }

    @ColumnTypeConverter
    fun fromStringListToJson(value: List<String>?): String? {
        return value?.let { jsonFormat.encodeToString(it) }
    }

    @ColumnTypeConverter
    fun fromJsonStringToList(value: String?): List<String>? {
        return value?.let { jsonFormat.decodeFromString(it) }
    }

    @ColumnTypeConverter
    fun fromRecipeSource(source: RecipeSource?): String? {
        return source?.name
    }

    @ColumnTypeConverter
    fun toRecipeSource(value: String?): RecipeSource? {
        return value?.let {
            RecipeSource.valueOf(it)
        }
    }
}
