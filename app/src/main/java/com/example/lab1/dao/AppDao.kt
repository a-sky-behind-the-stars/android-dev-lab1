package com.example.lab1.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import com.example.lab1.entity.ArtistEntity
import com.example.lab1.entity.SongEntity
import com.example.lab1.entity.SongWithArtist

@Dao
interface AppDao {
    //Artist DAO
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArtist(artistEntity: ArtistEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllArtists(artistsEntity: List<ArtistEntity>): List<Long>

    @Update
    suspend fun updateArtist(artistEntity: ArtistEntity)

    @Delete
    suspend fun delArtist(artistEntity: ArtistEntity)

    @Delete
    suspend fun delArtistAll(artistsEntity: List<ArtistEntity>)

    @Query("DELETE FROM artists")
    suspend fun delAllArtists()

    @Query("SELECT * FROM artists")
    suspend fun getArtists() : List<ArtistEntity>

    //Song DAO
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSong(songEntity: SongEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllSongs(songsEntity: List<SongEntity>)

    @Update
    suspend fun updateSong(songEntity: SongEntity)

    @Delete
    suspend fun delSong(songEntity: SongEntity)

    @Query("DELETE FROM songs")
    suspend fun delAllSongs()

    @Transaction
    @Query("SELECT * FROM songs ORDER BY song_title")
    suspend fun getSongs() : List<SongWithArtist>
}