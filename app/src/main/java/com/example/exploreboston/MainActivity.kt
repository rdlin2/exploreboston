package com.example.exploreboston

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.exploreboston.data.DataRepository
import com.example.exploreboston.navigation.AppNavHost
import com.example.exploreboston.navigation.Routes
import com.example.exploreboston.ui.theme.ExplorebostonTheme

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExplorebostonTheme {
                val navController = rememberNavController()

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                val canNavigateBack = currentRoute != Routes.Home.route

                Scaffold(
                    topBar = {
                        ExploreTopBar(
                            title = getTitleForRoute(currentRoute, navBackStackEntry?.arguments),
                            canNavigateBack = canNavigateBack,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    },
                    bottomBar = {
                        // Only show the Home bar if NOT on the Home screen
                        if (currentRoute != Routes.Home.route) {
                            ExploreBottomBar(
                                onHomeClick = {
                                    navController.navigate(Routes.Home.route) {
                                        popUpTo(Routes.Home.route) {
                                            inclusive = true
                                        }
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    AppNavHost(
                        navController = navController,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

private fun getTitleForRoute(route: String?, args: Bundle?): String {
    return when (route) {
        Routes.Home.route -> "Explore Boston"
        Routes.Categories.route -> "Categories"
        Routes.LocationList.route -> {
            val categoryType = args?.getString(Routes.LocationList.ARG_CATEGORY_TYPE)
            DataRepository.getCategoryName(categoryType ?: "")
        }
        Routes.LocationDetail.route -> "Location Details"
        else -> "Explore"
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreTopBar(
    title: String,
    canNavigateBack: Boolean,
    onNavigateBack: () -> Unit
) {
    TopAppBar(
        title = { Text(title) },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    )
}

@Composable
fun ExploreBottomBar(onHomeClick: () -> Unit) {
    BottomAppBar(
        containerColor = MaterialTheme.colorScheme.primaryContainer
    ) {
        TextButton(
            onClick = onHomeClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Home, contentDescription = "Go Home")
            Text("Go Home")
        }
    }
}