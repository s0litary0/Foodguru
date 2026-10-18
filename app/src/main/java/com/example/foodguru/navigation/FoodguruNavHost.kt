package com.example.foodguru.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.foodguru.features.details.RecipeDetailsRoute
import com.example.foodguru.features.home.HomeRoute
import com.example.foodguru.features.search.SearchRoute


@Composable
fun FoodguruNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Home.route,
        modifier = modifier,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { it }
            ) + fadeIn()
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { -it }
            ) + fadeOut()
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { -it }
            ) + fadeIn()
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { it }
            ) + fadeOut()
        }
    ) {
        composable(route = Home.route) {
            HomeRoute(
                onRecipeClick = { recipeId ->
                    navController.navigateToSingleRecipe(recipeId)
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
        composable(route = MyRecipes.route) {

        }
        composable(route = Profile.route) {

        }
        composable(
            route = SingleRecipe.routeWithArgs,
            arguments = SingleRecipe.arguments
        ) {
            RecipeDetailsRoute()
        }
    }
}

fun NavHostController.navigateSingleTopTo(route: String) =
    this.navigate(route = route) {
        restoreState = true
        launchSingleTop = true
    }

private fun NavHostController.navigateToSingleRecipe(recipeId: Long) {
    this.navigateSingleTopTo(route = "${SingleRecipe.route}/$recipeId")
}