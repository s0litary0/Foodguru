package com.example.foodguru.presentation.recipes.my

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.foodguru.R
import com.example.foodguru.presentation.recipes.my.components.MyRecipeCard

@Composable
fun MyRecipesScreen(
    modifier: Modifier = Modifier,
    uiState: MyRecipesUiState,
    onRecipeClick: (Long) -> Unit,
    onRecipeDelete: (String) -> Unit,
    onRetryClick: () -> Unit
) {
    when (uiState) {
        MyRecipesUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }

        MyRecipesUiState.Empty -> {
            StateMessage(
                icon = {
                    Icon(
                        imageVector = Icons.Filled.Restaurant,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(36.dp)
                    )
                },
                iconContainerColor = MaterialTheme.colorScheme.primaryContainer,
                message = stringResource(R.string.my_recipes_empty),
                messageColor = MaterialTheme.colorScheme.onSurface,
                modifier = modifier
            )
        }

        is MyRecipesUiState.Error -> {
            StateMessage(
                icon = {
                    Icon(
                        imageVector = Icons.Filled.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.size(36.dp)
                    )
                },
                iconContainerColor = MaterialTheme.colorScheme.errorContainer,
                message = uiState.message,
                messageColor = MaterialTheme.colorScheme.error,
                modifier = modifier
            ) {
                FilledTonalButton(onClick = onRetryClick) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = stringResource(R.string.retry),
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }

        is MyRecipesUiState.Success -> {
            LazyColumn(
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 12.dp,
                    bottom = 96.dp // место под FAB
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = modifier.fillMaxSize()
            ) {
                items(
                    items = uiState.recipes,
                    key = { it.id }
                ) { recipe ->
                    MyRecipeCard(
                        recipe = recipe,
                        onClick = { onRecipeClick(recipe.id) },
                        onDeleteClick = {
                            recipe.remoteId?.let(onRecipeDelete)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun StateMessage(
    icon: @Composable () -> Unit,
    iconContainerColor: androidx.compose.ui.graphics.Color,
    message: String,
    messageColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(32.dp)
        ) {
            Surface(
                modifier = Modifier.size(80.dp),
                shape = CircleShape,
                color = iconContainerColor
            ) {
                Box(contentAlignment = Alignment.Center) { icon() }
            }

            Text(
                text = message,
                style = MaterialTheme.typography.titleMedium,
                color = messageColor,
                textAlign = TextAlign.Center
            )

            action?.invoke()
        }
    }
}