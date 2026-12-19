package com.example.foodguru.presentation.shared


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.foodguru.R
import com.example.foodguru.presentation.recipes.create.components.FloatingRecipeCreateButton


interface NavBarDestinationScreen {
    val icon: Int?
    val iconFilled: Int?
    val label: String
    val route: String
}


data object HomeNavScreen : NavBarDestinationScreen {
    override val icon = R.drawable.home_24px
    override val iconFilled = R.drawable.home_filled_24px
    override val label = "Home"
    override val route = "home"
}


data object SearchNavScreen : NavBarDestinationScreen {
    override val icon = R.drawable.search_24px
    override val iconFilled = R.drawable.search_24px
    override val label = "Search"
    override val route = "search"
}


data object MyRecipesNavScreen : NavBarDestinationScreen {
    override val icon = R.drawable.bookmark_24px
    override val iconFilled = R.drawable.bookmark_filled_24px
    override val label = "My Recipes"
    override val route = "my_recipes"
}


data object ProfileNavScreen : NavBarDestinationScreen {
    override val icon = R.drawable.person_24px
    override val iconFilled = R.drawable.person_filled_24px
    override val label = "Profile"
    override val route = "profile"
}

data object CreateRecipeNavScreen : NavBarDestinationScreen {
    override val icon = null
    override val iconFilled = null
    override val label = "Create recipe"
    override val route = "create-recipe"
}

data object RecipeDetailsNavScreen : NavBarDestinationScreen {
    override val icon = null
    override val iconFilled = null
    override val label = "Recipe details"
    override val route = "recipes/{recipe_id}"
}

data object LoginNavScreen : NavBarDestinationScreen {
    override val icon = null
    override val iconFilled = null
    override val label = "Login"
    override val route = "login"
}

data object SettingsNavScreen : NavBarDestinationScreen {
    override val icon = null
    override val iconFilled = null
    override val label = "Settings"
    override val route = "settings"
}

data object EditRecipeNavScreen : NavBarDestinationScreen {
    override val icon = null
    override val iconFilled = null
    override val label = "Edit recipe"
    override val route = "edit_recipe/{remoteId}"
}

val foodguruBottomNavBarScreens = listOf(
    HomeNavScreen,
    SearchNavScreen,
    MyRecipesNavScreen,
    ProfileNavScreen,
)

val allNavScreens = listOf(
    HomeNavScreen,
    SearchNavScreen,
    MyRecipesNavScreen,
    ProfileNavScreen,
    CreateRecipeNavScreen,
    RecipeDetailsNavScreen,
    LoginNavScreen,
    SettingsNavScreen,
    EditRecipeNavScreen
)

private val screensWithoutFab = listOf(
    CreateRecipeNavScreen,
    RecipeDetailsNavScreen,
    LoginNavScreen,
    SettingsNavScreen,
    EditRecipeNavScreen
)

private val screensWithoutBottomBar = listOf(
    LoginNavScreen
)

@Composable
fun AppLayout(
    topBar: @Composable () -> Unit,
    currentNavScreen: NavBarDestinationScreen,
    onNavBarItemClick: (NavBarDestinationScreen) -> Unit,
    onRecipeCreateClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Scaffold(
        topBar = topBar,
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = {
            if (currentNavScreen !in screensWithoutFab) {
                FloatingRecipeCreateButton(onClick = onRecipeCreateClick)
            }
        },
        bottomBar = {
            if (currentNavScreen !in screensWithoutBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    tonalElevation = 0.dp
                ) {
                    foodguruBottomNavBarScreens.forEach { screen ->
                        val selected = screen == currentNavScreen
                        NavigationBarItem(
                            selected = selected,
                            onClick = { onNavBarItemClick(screen) },
                            icon = {
                                val iconRes = if (selected) screen.iconFilled else screen.icon
                                iconRes?.let {
                                    Icon(
                                        painter = painterResource(id = it),
                                        contentDescription = screen.label
                                    )
                                }
                            },
                            label = {
                                Text(
                                    text = screen.label,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                selectedTextColor = MaterialTheme.colorScheme.onSurface,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            content()
        }
    }
}