package com.example.foodguru.presentation.recipes.search

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.foodguru.domain.model.Recipe
import com.example.foodguru.presentation.recipes.search.components.RecipeList
import com.example.foodguru.presentation.recipes.search.components.SearchTagsFilter
import com.example.foodguru.presentation.shared.AppSearchBar
import com.example.foodguru.presentation.shared.ScreenLayout
import com.example.foodguru.presentation.theme.FoodguruTheme

@Composable
fun SearchScreen(
    recipes: List<Recipe>,
    tags: List<Tag>,
    selectedTags: List<Tag>,
    toggleTag: (Tag) -> Unit,
    onRecipeClick: (Long) -> Unit,
    textFieldState: TextFieldState,
    searchResults: List<String>,
    onSearch: (String) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isLandscape =
        LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    val searchBar: @Composable () -> Unit = {
        AppSearchBar(
            modifier = Modifier.fillMaxWidth(),
            textFieldState = textFieldState,
            placeholder = "Search recipes...",
            searchResults = searchResults,
            onSearch = { query -> onSearch(query) },
        )
    }

    val tagsFilter: @Composable () -> Unit = {
        SearchTagsFilter(
            tags = tags,
            selectedTags = selectedTags,
            toggleTag = toggleTag,
            modifier = Modifier.fillMaxWidth()
        )
    }

    if (isLandscape) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = modifier.fillMaxSize()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxHeight()
            ) {
                searchBar()
                tagsFilter()
            }

            RecipeList(
                recipes = recipes,
                onRecipeClick = onRecipeClick,
                onRetry = onRetry,
                modifier = Modifier
                    .weight(0.6f)
                    .fillMaxHeight()
            )
        }
    } else {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = modifier.fillMaxSize()
        ) {
            searchBar()
            tagsFilter()
            RecipeList(
                recipes = recipes,
                onRecipeClick = onRecipeClick,
                onRetry = onRetry,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SearchScreenPreview() {
    FoodguruTheme {
        ScreenLayout {
            SearchScreen(
                recipes = emptyList(),
                tags = emptyList(),
                selectedTags = emptyList(),
                toggleTag = { },
                onRecipeClick = { },
                textFieldState = TextFieldState(),
                searchResults = emptyList(),
                onSearch = { },
                onRetry = { }
            )
        }
    }
}