package com.example.foodguru.data.local

import android.content.Context
import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import com.example.foodguru.data.local.dao.RecipeDao
import com.example.foodguru.data.local.entities.RecipeEntity


@Database(entities = [RecipeEntity::class] , version = 5)
@ColumnTypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun recipeDao() : RecipeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "foodguru_database"
                ).fallbackToDestructiveMigration(
                    true
                ).build().also { INSTANCE = it }
            }
        }

    }
}