package com.example.foodguru

import android.app.Application
import com.example.foodguru.data.repository.RecipeRepository
import dagger.hilt.android.HiltAndroidApp


@HiltAndroidApp
class FoodguruApplication : Application()