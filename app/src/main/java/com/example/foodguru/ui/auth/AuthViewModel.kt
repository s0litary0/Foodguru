package com.example.foodguru.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.data.remote.FcmTokenManager
import com.example.foodguru.domain.model.AuthStatus
import com.example.foodguru.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()

    val authStatus = authRepository
        .observeAuthState()
        .map { user ->
            if (user != null) {
                AuthStatus.Authenticated(user)
            } else {
                AuthStatus.Unauthenticated
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = AuthStatus.Loading
        )

//    init {
//        _uiState.update {
//            it.copy(user = authRepository.getCurrentUser())
//        }
//    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val user = authRepository.signIn(email, password)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        user = user
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.toUserMessage()
                    )
                }
            }
        }
    }

    fun signUp(email: String, password: String) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val user = authRepository.signUp(email, password)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        user = user
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.toUserMessage()
                    )
                }
            }
        }
    }

    fun signOut() {
        authRepository.signOut()

        _uiState.update {
            AuthUiState()
        }
    }

}

// Firebase exception mapping
fun Throwable.toUserMessage(): String = when (this) {
    is FirebaseAuthWeakPasswordException ->
        "Use at least 6 characters."

    // Must come before FirebaseAuthInvalidCredentialsException
    is FirebaseAuthInvalidCredentialsException ->
        "Wrong email or password."

    is FirebaseAuthUserCollisionException ->
        "This email already has an account."

    else ->
        "Something went wrong. Try again."
}