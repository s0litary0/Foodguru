package com.example.foodguru.navigation

import androidx.navigation.NavType
import androidx.navigation.navArgument

sealed interface FoodguruDestination {
    val route: String
}


data object Home : FoodguruDestination {
    override val route = "home"
}


data object Search : FoodguruDestination {
    override val route = "search"
}


data object MyRecipes : FoodguruDestination {
    override val route = "my_recipes"
}


data object Profile : FoodguruDestination {
    override val route = "profile"
}

data object Settings: FoodguruDestination {
    override val route = "settings"
}

data object CreateRecipe : FoodguruDestination {
    const val label = "Create recipe"
    override val route = "create-recipe"
}

data object EditRecipe : FoodguruDestination {
    const val label = "Edit recipe"
    override val route = "edit_recipe"
    const val recipeIdArg = "remote_id"
    val routeWithArgs = "$route/{${recipeIdArg}}"
    val arguments = listOf(
        navArgument(recipeIdArg,) {type = NavType.StringType}
    )
}

data object SingleRecipe : FoodguruDestination {
    const val label = "Recipe details"
    override val route = "recipes"
    const val recipeIdArg = "recipe_id"
    val routeWithArgs = "$route/{${recipeIdArg}}"
    val arguments = listOf(
        navArgument(recipeIdArg,) { type = NavType.LongType }
    )
}


data object Login : FoodguruDestination {
    const val label = "Login"
    override val route = "login"
}