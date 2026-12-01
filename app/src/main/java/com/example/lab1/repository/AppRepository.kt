package com.example.lab1.repository

import com.example.lab1.dto.TrackDto
import com.example.lab1.model.Artist
import com.example.lab1.model.MyListable
import com.example.lab1.model.Song

interface AppRepository {
    fun getAllData(): List<MyListable>
    fun getLocalArtists(): List<Artist>
    fun getLocalSongs(): List<Song>

    suspend fun addArtistsToDb(artists: List<Artist>):List<Long>
    suspend fun addSongsToDb(songs: List<Song>)
    suspend fun getAllDataFromDb(): List<MyListable>
    suspend fun updateArtistInDb(artist: Artist)
    suspend fun updateSongInDb(song: Song)
    suspend fun deleteArtist(artist: Artist)
    suspend fun deleteSong(song: Song)
    suspend fun clearAllData()

    suspend fun loadSongsFromApi(query: String): List<TrackDto>
}