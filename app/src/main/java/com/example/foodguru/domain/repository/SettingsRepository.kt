package com.example.foodguru.domain.repository

import com.example.foodguru.domain.model.AppTheme
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val theme: Flow<AppTheme>

    suspend fun saveTheme(theme: AppTheme)
}