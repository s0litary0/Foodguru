package com.example.foodguru

import android.app.Application
import com.example.foodguru.data.repository.RecipeRepository

class FoodguruApplication : Application() {

    val recipeRepository: RecipeRepository by lazy {
        RecipeRepository()
    }
}