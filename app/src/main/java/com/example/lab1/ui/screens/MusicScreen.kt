package com.example.lab1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab1.AppViewModel
import com.example.lab1.model.Artist
import com.example.lab1.model.Song
import com.example.lab1.ui.components.ArtistCard
import com.example.lab1.ui.components.SongCard

@Composable
fun MusicScreen(username: String,
                modifier: Modifier = Modifier,
                appViewModel: AppViewModel = viewModel(),
                onOpenDetails: () -> Unit = {}) {
    val song by appViewModel.MusicScreenText.collectAsStateWithLifecycle()
    val appList by appViewModel.appLiveList.observeAsState(emptyList())
    LaunchedEffect(Unit) { appViewModel.loadAll() }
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

        LazyColumn(modifier = Modifier.fillMaxSize().weight(1f),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)){

            items(items = appList, key = { it.id }) { item ->
                when (item) {
                    is Artist -> ArtistCard(
                        artist = item,
                        onDelBtnClick = { appViewModel.deleteArtist(item) })
                    is Song -> SongCard(
                        song = item,
                        onDelBtnClick = { appViewModel.deleteSong(item) },
                        onClick = {
                            appViewModel.selectSong(item)
                            onOpenDetails()
                        })
                }
            }

        }
        Button(modifier = Modifier.fillMaxWidth(),
            onClick = { appViewModel.loadFromApi() }) { Text("Завантажити з API") }

        Button(modifier = Modifier.fillMaxWidth(),
            onClick = { appViewModel.seedDb() }) { Text("Заповнити БД") }

        Button(modifier = Modifier.fillMaxWidth(),
            onClick = { appViewModel.clearDb() }) { Text("Очистити БД") }

    }
}