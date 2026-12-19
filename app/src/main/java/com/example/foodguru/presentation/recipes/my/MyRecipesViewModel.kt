package com.example.foodguru.presentation.recipes.my

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.domain.usecase.recipe.DeleteRecipeUseCase
import com.example.foodguru.domain.usecase.recipe.GetMyRecipesUseCase
import com.example.foodguru.domain.usecase.recipe.RefreshRecipesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyRecipesViewModel @Inject constructor(
    private val getMyRecipesUseCase: GetMyRecipesUseCase,
    private val deleteRecipeUseCase: DeleteRecipeUseCase,
    private val refreshRecipesUseCase: RefreshRecipesUseCase
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<MyRecipesUiState>(MyRecipesUiState.Loading)

    val uiState = _uiState.asStateFlow()

//    init {
//        loadMyRecipes()
//    }

    fun loadMyRecipes() {
        viewModelScope.launch {
            _uiState.value = MyRecipesUiState.Loading

            try {
//                refreshRecipesUseCase()

                val recipes = getMyRecipesUseCase()

                _uiState.value = if (recipes.isEmpty()) {
                    MyRecipesUiState.Empty
                } else {
                    MyRecipesUiState.Success(recipes)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = MyRecipesUiState.Error(
                    message = e.localizedMessage
                        ?: "Failed to load recipes"
                )
            }
        }
    }

    fun clearRecipes() {
        _uiState.value = MyRecipesUiState.Loading
    }

    fun deleteMyRecipe(remoteId: String) {
        viewModelScope.launch {
            try {
                deleteRecipeUseCase(remoteId)
                loadMyRecipes()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = MyRecipesUiState.Error(
                    message = e.localizedMessage
                        ?: "Failed to delete recipe"
                )
            }
        }
    }
}