package com.example.lab1.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
fun MusicScreen(username: String,
                modifier: Modifier = Modifier,
                appViewModel: AppViewModel = viewModel(),
                onOpenDetails: () -> Unit = {}) {
    val song by appViewModel.MusicScreenText.collectAsStateWithLifecycle()
    Column(modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Привіт $username! $song",
        )
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {appViewModel.updateMusicScreenText("Зараз відтворюється пісня!") }
        ) {
            Text(
                text = "Відтворити пісню"
            )
        }
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = onOpenDetails
        ) {
            Text(
                text = "Більше деталей про пісню"
            )
        }
    }
}