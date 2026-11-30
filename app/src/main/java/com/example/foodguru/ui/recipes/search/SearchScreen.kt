package com.example.foodguru.ui.recipes.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.foodguru.ui.shared.AppSearchBar
import com.example.foodguru.ui.shared.ScreenLayout
import com.example.foodguru.ui.recipes.search.components.RecipeList
import com.example.foodguru.ui.recipes.search.components.SearchTagsFilter
import com.example.foodguru.ui.theme.FoodguruTheme
import com.example.foodguru.domain.model.Recipe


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
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
    ) {
        AppSearchBar(
            modifier = Modifier.fillMaxWidth(),
            textFieldState = textFieldState,
            placeholder = "Search recipes...",
            searchResults = searchResults,
            onSearch = { query ->
                onSearch(query)
            },
        )
        SearchTagsFilter(
            tags = tags,
            selectedTags = selectedTags,
            toggleTag = toggleTag
        )
        RecipeList(
            recipes = recipes,
            onRecipeClick = onRecipeClick,
            onRetry = onRetry
        )
    }
}


@Preview(
    showBackground = true,
//    uiMode = Configuration.UI_MODE_NIGHT_YES
)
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