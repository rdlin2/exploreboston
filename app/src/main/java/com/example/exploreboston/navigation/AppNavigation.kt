package com.example.exploreboston.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.exploreboston.screens.*

sealed class Routes(val route: String) {
    object Home : Routes("home")
    object Categories : Routes("categories")

    object LocationList : Routes("location_list/{categoryType}") {
        const val ARG_CATEGORY_TYPE = "categoryType"
        fun createRoute(categoryType: String) = "location_list/$categoryType"
    }

    object LocationDetail : Routes("location_detail/{locationId}") {
        const val ARG_LOCATION_ID = "locationId"
        fun createRoute(locationId: Int) = "location_detail/$locationId"
    }
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.Home.route,
        modifier = modifier
    ) {
        composable(Routes.Home.route) {
            HomeScreen(
                onStartTourClick = {
                    navController.navigate(Routes.Categories.route)
                }
            )
        }

        composable(Routes.Categories.route) {
            CategoriesScreen(
                onCategoryClick = { categoryType ->
                    navController.navigate(Routes.LocationList.createRoute(categoryType))
                }
            )
        }

        composable(
            route = Routes.LocationList.route,
            arguments = listOf(navArgument(Routes.LocationList.ARG_CATEGORY_TYPE) {
                type = NavType.StringType
            })
        ) { backStackEntry ->
            val categoryType =
                backStackEntry.arguments?.getString(Routes.LocationList.ARG_CATEGORY_TYPE)

            if (categoryType != null) {
                LocationListScreen(
                    categoryType = categoryType,
                    onLocationClick = { locationId ->
                        navController.navigate(Routes.LocationDetail.createRoute(locationId))
                    }
                )
            } else {
                navController.popBackStack() // Go back if arg is missing
            }
        }

        composable(
            route = Routes.LocationDetail.route,
            arguments = listOf(navArgument(Routes.LocationDetail.ARG_LOCATION_ID) {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            val locationId =
                backStackEntry.arguments?.getInt(Routes.LocationDetail.ARG_LOCATION_ID)

            if (locationId != null) {
                LocationDetailScreen(locationId = locationId)
            } else {
                navController.popBackStack()
            }
        }
    }
}