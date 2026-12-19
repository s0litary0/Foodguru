package com.example.foodguru.presentation.profile


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.data.remote.firebase.FcmTokenManager
import com.example.foodguru.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val fcmTokenManager: FcmTokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadProfile()
    }

    private fun loadProfile() {
        val user = authRepository.getCurrentUser()

        _uiState.update {
            it.copy(
                user = user,
                isLoading = false
            )
        }
    }

    fun signOut() {
        authRepository.signOut()
    }

    fun saveFcmToken() {
        viewModelScope.launch {
            try {
                fcmTokenManager.saveCurrentToken()
            } catch (e: Exception) {
                Log.d("FCM", e.message ?: "")
            }
        }
    }
}