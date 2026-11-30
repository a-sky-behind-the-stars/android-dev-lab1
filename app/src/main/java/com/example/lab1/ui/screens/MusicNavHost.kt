package com.example.lab1.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab1.AppViewModel

@Composable
fun MusicNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val appViewModel: AppViewModel = viewModel()

    NavHost(navController = navController, startDestination = "music", modifier = modifier) {
        composable("music") {
            MusicScreen(
                username = "user",
                appViewModel = appViewModel,
                onOpenDetails = { navController.navigate("details") }
            )
        }
        composable(route = "details") {
            DetailsScreen(
                appViewModel = appViewModel,
                onBack = { navController.navigateUp() }
            )
        }
    }
}