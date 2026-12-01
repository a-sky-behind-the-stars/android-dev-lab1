package com.example.lab1.repository

import com.example.lab1.api.DeezerApi
import com.example.lab1.dto.TrackDto
import com.example.lab1.dao.AppDao
import com.example.lab1.model.Artist
import com.example.lab1.model.Song
import com.example.lab1.model.MyListable
import com.example.lab1.util.toDomain
import com.example.lab1.util.toEntity

class AppRepositoryImpl(
    private val appDao: AppDao,
    private val api: DeezerApi
) : AppRepository {
    override suspend fun loadSongsFromApi(query: String): List<TrackDto> {
        val response = api.searchTracks(query)
        return if (response.isSuccessful) {
            response.body()?.data ?: emptyList()
        } else {
            emptyList()
        }
    }

    override suspend fun addArtistsToDb(artists: List<Artist>) =
        appDao.insertAllArtists(artists.map { it.toEntity() })

    override suspend fun addSongsToDb(songs: List<Song>) =
        appDao.insertAllSongs(songs.map { it.toEntity() })

    override suspend fun getAllDataFromDb(): List<MyListable> =
        appDao.getArtists().map { it.toDomain() } +
                appDao.getSongs().map { it.toDomain() }

    override suspend fun updateSongInDb(song: Song) = appDao.updateSong(song.toEntity())
    override suspend fun updateArtistInDb(artist: Artist) = appDao.updateArtist(artist.toEntity())
    override suspend fun deleteSong(song: Song) = appDao.delSong(song.toEntity())
    override suspend fun deleteArtist(artist: Artist) = appDao.delArtist(artist.toEntity())

    override fun getLocalArtists(): List<Artist> {
        return myArtistList
    }

    override fun getLocalSongs(): List<Song> {
        return myAppList.filterIsInstance<Song>()
    }

    override suspend fun clearAllData() {
        appDao.delAllSongs()
        appDao.delAllArtists()
    }

    val myArtistList: List<Artist> = listOf(
        Artist("Black Sky Giant", "Argentina", 1),
        Artist("Karl Casey", "USA", 2),
        Artist("no_4mat", "USA", 3),
        Artist("Vacations", "Australia", 4),
        Artist("Caravan Palace", "France", 5)

    )
    val myAppList: List<MyListable> = listOf(
        myArtistList[0],
        Song("Vestiges Of A Hard Landing", 203, myArtistList[0], 11),
        Song("Drifting Cosmonaut", 682, myArtistList[0], 12),
        myArtistList[1],
        Song("Miami Sky", 245, myArtistList[1], 13),
        Song("Glitch In Reality", 207, myArtistList[1], 14),
        myArtistList[2],
        Song("1992", 132, myArtistList[2], 15),
        myArtistList[3],
        Song("Telephones", 191, myArtistList[3], 16),
        myArtistList[4]

    )

    override fun getAllData(): List<MyListable> {
        return myAppList
    }
}