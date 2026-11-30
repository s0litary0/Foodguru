package com.example.foodguru.navigation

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
import com.example.foodguru.ui.auth.AuthViewModel
import com.example.foodguru.ui.auth.AuthRoute
import com.example.foodguru.ui.recipes.details.RecipeDetailsRoute
import com.example.foodguru.ui.home.HomeRoute
import com.example.foodguru.ui.profile.ProfileRoute
import com.example.foodguru.ui.recipes.create.CreateRecipeRoute
import com.example.foodguru.ui.recipes.search.SearchRoute
import com.example.foodguru.ui.shared.AppLoader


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
                // Your existing authenticated destinations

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
                    // MyRecipesRoute()
                }

                composable(
                    route = SingleRecipe.routeWithArgs,
                    arguments = SingleRecipe.arguments
                ) {
                    RecipeDetailsRoute()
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
    this.navigateSingleTopTo(route = "${SingleRecipe.route}/$recipeId")
}