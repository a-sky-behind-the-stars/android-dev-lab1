package com.example.lab1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab1.AppViewModel

@Composable
fun PlaylistScreen(username: String,
                   modifier: Modifier = Modifier,
                   appViewModel: AppViewModel = viewModel()) {
    val playlist by appViewModel.PlaylistScreenText.collectAsStateWithLifecycle()
    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Привіт $username! $playlist",
        )
        Button(
            modifier = Modifier,
            onClick = {appViewModel.updatePlaylistScreenText("Плейлист завантажено") }
        ) {
            Text(
                text = "Завантажити плейлист"
            )
        }
    }
}