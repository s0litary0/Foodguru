package com.example.foodguru.navigation

import SettingsRoute
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.foodguru.domain.model.AuthStatus
import com.example.foodguru.presentation.auth.AuthViewModel
import com.example.foodguru.presentation.auth.AuthRoute
import com.example.foodguru.presentation.recipes.details.RecipeDetailsRoute
import com.example.foodguru.presentation.home.HomeRoute
import com.example.foodguru.presentation.profile.ProfileRoute
import com.example.foodguru.presentation.recipes.create.CreateRecipeRoute
import com.example.foodguru.presentation.recipes.edit.EditRecipeRoute
import com.example.foodguru.presentation.recipes.my.MyRecipesRoute
import com.example.foodguru.presentation.recipes.search.SearchRoute
import com.example.foodguru.presentation.shared.AppLoader


@Composable
fun FoodguruNavHost(
    navController: NavHostController,
    viewModel: AuthViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val authStatus by viewModel.authStatus.collectAsStateWithLifecycle()

    when (authStatus) {
        AuthStatus.Loading -> {
            AppLoader()
        }

        AuthStatus.Unauthenticated -> {
            NavHost(
                navController = navController,
                startDestination = Login.route,
                modifier = modifier
            ) {
                composable(route = Login.route) {
                    AuthRoute(
                        onLoginSuccess = {
                            navController.navigate(Home.route) {
                                popUpTo(Login.route) {
                                    inclusive = true
                                }
                            }
                        }
                    )
                }

            }
        }

        is AuthStatus.Authenticated -> {
            NavHost(
                navController = navController,
                startDestination = Home.route,
                modifier = modifier,
                enterTransition = {
                    slideInHorizontally { it } + fadeIn()
                },
                exitTransition = {
                    slideOutHorizontally { -it } + fadeOut()
                },
                popEnterTransition = {
                    slideInHorizontally { -it } + fadeIn()
                },
                popExitTransition = {
                    slideOutHorizontally { it } + fadeOut()
                }
            ) {
                composable(
                    route = "edit_recipe/{remoteId}"
                ) { backStackEntry ->

                    val remoteId = backStackEntry.arguments
                        ?.getString("remoteId")
                        ?: return@composable

                    EditRecipeRoute(
                        remoteId = remoteId,
                        onBackClick = {
                            navController.popBackStack()
                        },
                        onEditSuccess = {
                            navController.navigate(MyRecipes.route)
                        }
                    )
                }

                composable(route = Settings.route) {
                    SettingsRoute()
                }

                composable(route = Home.route) {
                    HomeRoute(
                        onRecipeClick = { recipeId ->
                            navController.navigateToSingleRecipe(recipeId)
                        },
                        onCreateRecipeClick = {
                            navController.navigateSingleTopTo(CreateRecipe.route)
                        }
                    )
                }

                composable(route = Search.route) {
                    SearchRoute(
                        onRecipeClick = { recipeId ->
                            navController.navigateToSingleRecipe(recipeId)
                        }
                    )
                }

                composable(route = Profile.route) {
                    ProfileRoute()
                }

                composable(route = MyRecipes.route) {
                     MyRecipesRoute(
                         onRecipeClick = { recipeId ->
                             navController.navigateToSingleRecipe(recipeId)
                         }
                     )
                }

                composable(
                    route = SingleRecipe.routeWithArgs,
                    arguments = SingleRecipe.arguments
                ) {
                    RecipeDetailsRoute(
                        onEditClick = { remoteId -> navController.navigate("edit_recipe/${remoteId}") }
                    )
                }

                composable(route = CreateRecipe.route) {
                    CreateRecipeRoute(
                        onBackClick = {
                            navController.navigateUp()
                        }
                    )
                }
            }
        }
    }
}

fun NavHostController.navigateSingleTopTo(route: String) =
    this.navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }

        launchSingleTop = true
        restoreState = true
    }

private fun NavHostController.navigateToSingleRecipe(recipeId: Long) {
    this.navigate("${SingleRecipe.route}/$recipeId") {
        launchSingleTop = true

        popUpTo(SingleRecipe.routeWithArgs) {
            inclusive = true
        }
    }
}