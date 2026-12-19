package com.example.foodguru.data.repository

import com.example.foodguru.data.local.preferences.UserPreferencesDataSource
import com.example.foodguru.domain.model.AppTheme
import com.example.foodguru.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val dataSource: UserPreferencesDataSource
) : SettingsRepository {

    override val theme: Flow<AppTheme> = dataSource.theme

    override suspend fun saveTheme(theme: AppTheme) {
        dataSource.saveTheme(theme)
    }
}