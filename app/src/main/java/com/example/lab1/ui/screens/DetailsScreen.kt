package com.example.lab1.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab1.AppViewModel

@Composable
fun DetailsScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
    appViewModel: AppViewModel = viewModel()
) {
    val selectedSong by appViewModel.selectedSong.observeAsState(null)
    var title by remember { mutableStateOf("") }

    LaunchedEffect(selectedSong) {
        selectedSong?.let { title = it.title }
    }

    Column(modifier = modifier.padding(16.dp)) {
        Button(onClick = onBack) { Text("Повернутися назад") }
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Назва пісні") }
        )
        Button(
            onClick = {
                selectedSong?.let { song ->
                    appViewModel.updateSong(song.copy(title = title))
                }
                onBack()
            },
            enabled = selectedSong != null
        ) { Text("Зберегти") }
    }
}