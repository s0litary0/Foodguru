package com.example.foodguru.presentation.recipes.search

import android.util.Log
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodguru.domain.model.Recipe
import com.example.foodguru.domain.usecase.recipe.GetRecipesUseCase
import com.example.foodguru.domain.usecase.recipe.RefreshRecipesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

private const val TAG = "SearchViewModel"

private data class SearchInputs(
    val recipes: List<Recipe>,
    val tags: List<Tag>
)

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val getRecipesUseCase: GetRecipesUseCase,
    private val refreshRecipesUseCase: RefreshRecipesUseCase
) : ViewModel() {

    val textFieldState = TextFieldState()

    private val selectedTags = MutableStateFlow<List<Tag>>(emptyList())
    private val isLoading = MutableStateFlow(false)
    private val retryTrigger = MutableStateFlow(0)

    @OptIn(FlowPreview::class)
    private val debouncedQuery = snapshotFlow {
        textFieldState.text.toString().trim()
    }
        .debounce(300.milliseconds)
        .distinctUntilChanged()

    init {
        refreshRecipes()

        Log.d(TAG, "ViewModel init - this@SearchViewModel = $this")
    }

    private fun refreshRecipes() {
        viewModelScope.launch {
            refreshRecipesUseCase()
                .onFailure { error ->
                    Log.e(TAG, "Failed to refresh recipes", error)
                }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private val searchInputs = retryTrigger.flatMapLatest {
        getRecipesUseCase()
            .map { recipes ->
                SearchInputs(
                    recipes = recipes,
                    tags = recipes
                        .flatMap { it.tags }
                        .distinct()
                        .map(::Tag)
                )
            }
    }

    val uiState: StateFlow<SearchUiState> = combine(
        searchInputs,
        debouncedQuery,
        selectedTags,
        isLoading
    ) { inputs, query, selectedTags, loading ->

        if (loading) {
            return@combine SearchUiState.Loading
        }

        val filteredRecipes = inputs.recipes.filter { recipe ->

            val matchesQuery =
                query.isEmpty() ||
                        recipe.name.contains(query, ignoreCase = true)

            val matchesTags =
                selectedTags.all { tag ->
                    tag.label in recipe.tags
                }

            matchesQuery && matchesTags
        }

        SearchUiState.Success(
            recipes = filteredRecipes,
            tags = inputs.tags,
            selectedTags = selectedTags,
            searchResults = filteredRecipes.map { it.name }
        )
    }
        .catch {
            emit(SearchUiState.Error("Failed to load recipes"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SearchUiState.Loading
        )

    fun toggleTag(tag: Tag) {
        selectedTags.update { selected ->
            if (tag in selected) {
                selected - tag
            } else {
                selected + tag
            }
        }
    }

    fun onSearch(query: String) {
        if (query.trim().isEmpty()) {
            return
        }

        textFieldState.edit {
            replace(0, length, query.trim())
        }
    }

    fun retry() {
        viewModelScope.launch {
            isLoading.value = true

            try {
                refreshRecipesUseCase()
                    .onFailure { error ->
                        Log.e(TAG, "Retry failed", error)
                    }

                retryTrigger.update { it + 1 }
            } finally {
                isLoading.value = false
            }
        }
    }

    override fun onCleared() {
        Log.d(TAG, "ViewModel onCleared - this@SearchViewModel = $this")
        super.onCleared()
    }
}