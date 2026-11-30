package com.example.foodguru.ui.profile


import androidx.lifecycle.ViewModel
import com.example.foodguru.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository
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
}