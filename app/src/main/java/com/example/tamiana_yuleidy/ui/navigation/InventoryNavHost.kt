package com.example.tamiana_yuleidy.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.tamiana_yuleidy.ui.inventory.AssetListScreen
import com.example.tamiana_yuleidy.ui.login.LoginScreen
import com.example.tamiana_yuleidy.ui.menu.MainMenuScreen
import com.example.tamiana_yuleidy.ui.registration.AssetRegistrationScreen

/** Define cómo se pasa de una pantalla a otra: login, menú, registro y listado. */
@Composable
fun InventoryNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = LoginRoute,
        modifier = modifier,
    ) {
        composable<LoginRoute> {
            LoginScreen(
                onLoginSuccess = { volunteer ->
                    // Se saca el login del historial para que el botón atrás no vuelva a él.
                    navController.navigate(MainMenuRoute(volunteer.displayName)) {
                        popUpTo<LoginRoute> { inclusive = true }
                    }
                },
            )
        }

        composable<MainMenuRoute> { backStackEntry ->
            val menuRoute: MainMenuRoute = backStackEntry.toRoute()
            MainMenuScreen(
                volunteerName = menuRoute.volunteerName,
                onRegisterAssetClick = { navController.navigate(AssetRegistrationRoute) },
                onViewInventoryClick = { navController.navigate(AssetListRoute) },
                onLogOutClick = {
                    navController.navigate(LoginRoute) {
                        popUpTo<MainMenuRoute> { inclusive = true }
                    }
                },
            )
        }

        composable<AssetRegistrationRoute> {
            AssetRegistrationScreen(onNavigateUp = { navController.navigateUp() })
        }

        composable<AssetListRoute> {
            AssetListScreen(onNavigateUp = { navController.navigateUp() })
        }
    }
}
