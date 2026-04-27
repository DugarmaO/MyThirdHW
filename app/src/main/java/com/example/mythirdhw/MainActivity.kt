package com.example.mythirdhw

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mythirdhw.ui.theme.MyThirdHWTheme
import com.example.mythirdhw.uii.MangaViewModel
import com.example.mythirdhw.uii.screens.MangaDetailsScreen
import com.example.mythirdhw.uii.screens.MangaListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyThirdHWTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MangaApp()
                }
            }
        }
    }
}

object Routes {
    const val LIST = "list"
    const val DETAILS = "details/{id}"
    fun details(id: Int) = "details/$id"
}

@androidx.compose.runtime.Composable
fun MangaApp() {
    val vm: MangaViewModel = viewModel()
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LIST
    ) {
        composable(Routes.LIST) {
            val ui by vm.uiState.collectAsState()

            MangaListScreen(
                ui = ui,
                onSearchChange = vm::onSearchChange,
                onItemClick = { id ->
                    vm.loadDetails(id)
                    navController.navigate(Routes.details(id))
                },
                onRetry = vm::loadInitial
            )
        }

        composable(
            route = Routes.DETAILS,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("id") ?: return@composable
            val detailsState by vm.detailsState.collectAsState()

            MangaDetailsScreen(
                ui = detailsState,
                onBack = { navController.navigateUp() },
                onRetry = { vm.loadDetails(id) }
            )
        }
    }
}

