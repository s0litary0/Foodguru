package com.example.foodguru

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.foodguru.navigation.CreateRecipe
import com.example.foodguru.presentation.shared.AppLayout
import com.example.foodguru.presentation.shared.BackTopAppBar
import com.example.foodguru.presentation.shared.HomeNavScreen
import com.example.foodguru.presentation.shared.MyRecipesNavScreen
import com.example.foodguru.presentation.shared.ProfileNavScreen
import com.example.foodguru.presentation.shared.SearchNavScreen
import com.example.foodguru.presentation.shared.TitleTopAppBar
import com.example.foodguru.navigation.FoodguruNavHost
import com.example.foodguru.navigation.SingleRecipe
import com.example.foodguru.navigation.navigateSingleTopTo
import com.example.foodguru.presentation.settings.SettingsViewModel
import com.example.foodguru.presentation.shared.CreateRecipeNavScreen
import com.example.foodguru.presentation.shared.EditRecipeNavScreen
import com.example.foodguru.presentation.shared.SettingsNavScreen
import com.example.foodguru.presentation.shared.allNavScreens
import com.example.foodguru.presentation.theme.FoodguruTheme
import com.example.foodguru.presentation.theme.onBackgroundDark
import dagger.hilt.android.AndroidEntryPoint


private const val TAG = "MyActivity"


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "Activity onCreate - this@MainActivity = $this")
        enableEdgeToEdge()
        setContent {
            FoodguruApp()
        }
    }
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "Activity onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "Activity onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "Activity onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "Activity onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "Activity onDestroy - isChangingConfigurations = $isChangingConfigurations")
    }
}


@Composable
fun FoodguruApp(
    settingsViewModel: SettingsViewModel = hiltViewModel()
) {
    val theme by settingsViewModel.theme.collectAsStateWithLifecycle()


    FoodguruTheme(
        appTheme = theme
    ) {
        val navController = rememberNavController()
        val currentBackStack by navController.currentBackStackEntryAsState()
        val currentDestination = currentBackStack?.destination
        val currentNavScreen = allNavScreens.find { screen ->
            currentDestination?.route == screen.route
        } ?: SearchNavScreen

        AppLayout(
            topBar = {
                when (currentDestination?.route) {
                    HomeNavScreen.route -> {
                        TitleTopAppBar(
                            title = HomeNavScreen.label,
                            navigationIcon = {
                                IconButton(
                                    onClick = { navController.navigateSingleTopTo(SettingsNavScreen.route) },
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Settings,
                                        modifier = Modifier.size(32.dp),
                                        contentDescription = stringResource(R.string.settings)
                                    )
                                }
                            }
                        )
                    }
                    SearchNavScreen.route -> {
                        TitleTopAppBar(title = SearchNavScreen.label)
                    }
                    MyRecipesNavScreen.route -> {
                        TitleTopAppBar(title = MyRecipesNavScreen.label)
                    }
                    ProfileNavScreen.route -> {
                        TitleTopAppBar(
                            title = ProfileNavScreen.label,
                            navigationIcon = {
                                IconButton(
                                    onClick = { navController.navigateSingleTopTo(SettingsNavScreen.route) },
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Settings,
                                        modifier = Modifier.size(32.dp),
                                        contentDescription = stringResource(R.string.settings)
                                    )
                                }
                            }
                        )
                    }
                    SettingsNavScreen.route -> {
                        TitleTopAppBar(title = SettingsNavScreen.label)
                    }
                    SingleRecipe.routeWithArgs -> {
                        BackTopAppBar(
                            title = SingleRecipe.label,
                            onBackClicked = { navController.popBackStack() }
                        )
                    }
                    CreateRecipeNavScreen.route -> {
                        BackTopAppBar(
                            title = CreateRecipeNavScreen.label,
                            onBackClicked = { navController.popBackStack() }
                        )
                    }
                    EditRecipeNavScreen.route -> {
                        BackTopAppBar(
                            title = EditRecipeNavScreen.label,
                            onBackClicked = { navController.navigate(MyRecipesNavScreen.route)}
                        )
                    }
                }
            },
            currentNavScreen = currentNavScreen,
            onNavBarItemClick = { newNavScreen ->
                navController.navigateSingleTopTo(newNavScreen.route)
            },
            onRecipeCreateClick = {
                navController.navigateSingleTopTo(CreateRecipe.route)
            }
        ) {
            FoodguruNavHost(
                navController = navController,
            )
        }
    }
}