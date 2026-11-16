package com.example.lab1.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun MusicNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "music", modifier = modifier) {
        composable("music"){
            MusicScreen(username = "user",
                onOpenDetails = {navController.navigate("details")}
            )
        }
        composable(route="details"){
            DetailsScreen(onBack = {navController.navigateUp()})
        }
    }
}