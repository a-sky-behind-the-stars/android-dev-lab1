package com.example.lab1

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.lab1.model.Artist
import com.example.lab1.model.MyListable
import com.example.lab1.model.Song
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val _MusicScreenText = MutableStateFlow("Жодних пісень не відтворюється")
    val MusicScreenText : StateFlow<String> = _MusicScreenText.asStateFlow()
    fun updateMusicScreenText(newString: String){
        _MusicScreenText.value = newString
    }

    private val _PlaylistScreenText = MutableStateFlow("Ніякого плейлисту не завантажено")
    val PlaylistScreenText : StateFlow<String> = _PlaylistScreenText.asStateFlow()
    fun updatePlaylistScreenText(newString : String){
        _PlaylistScreenText.value = newString
    }

    fun loadFromApi() = viewModelScope.launch {
        val tracks = appRepository.loadSongsFromApi("synthwave")

        if (tracks.isEmpty()) {
            updateMusicScreenText("Не вдалося завантажити дані")
            return@launch
        }

        appRepository.clearAllData()

        val artists = tracks.map { it.artist }.distinctBy { it.id }
        val rowIds = appRepository.addArtistsToDb(
            artists.map { Artist(name = it.name, country = "", id = 0) }
        )
        val localId = artists.zip(rowIds).associate { (dto, rowId) -> dto.id to rowId }

        val songs = tracks.map {
            Song(
                title = it.title,
                durationSec = it.duration,
                artist = Artist(
                    name = it.artist.name,
                    country = "",
                    id = localId.getValue(it.artist.id).toInt()
                ),
                id = 0
            )
        }
        appRepository.addSongsToDb(songs)
        loadAll()
    }

    private val _selectedSong = MutableLiveData<Song?>(null)
    val selectedSong: LiveData<Song?> = _selectedSong

    fun selectSong(song: Song) { _selectedSong.value = song }

    fun loadAll() = viewModelScope.launch {
        _appLiveList.value = appRepository.getAllDataFromDb()
    }
    fun seedDb() = viewModelScope.launch {
        appRepository.addArtistsToDb(appRepository.getLocalArtists())
        appRepository.addSongsToDb(appRepository.getLocalSongs())
        loadAll()
    }
    fun clearDb() = viewModelScope.launch {
        appRepository.clearAllData()
        loadAll()
    }
    fun deleteArtist(artist: Artist) = viewModelScope.launch {
        appRepository.deleteArtist(artist)
        loadAll()
    }
    fun updateArtist(artist: Artist) = viewModelScope.launch {
        appRepository.updateArtistInDb(artist)
        loadAll()
    }
    fun deleteSong(song: Song) = viewModelScope.launch {
        appRepository.deleteSong(song)
        loadAll()
    }
    fun updateSong(song: Song) = viewModelScope.launch {
        appRepository.updateSongInDb(song)
        loadAll()
    }

    private val appRepository = (application as Lab1AppDb).appRepository
    private val _appLiveList = MutableLiveData<List<MyListable>>(emptyList())
    val appLiveList: LiveData<List<MyListable>> = _appLiveList
}