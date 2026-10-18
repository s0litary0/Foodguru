package com.example.foodguru.core.database

import androidx.room3.ColumnTypeConverter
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
}
