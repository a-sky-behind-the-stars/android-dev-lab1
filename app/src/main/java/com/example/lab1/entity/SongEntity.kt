package com.example.lab1.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import androidx.room3.ForeignKey

@Entity(
    tableName = "songs", foreignKeys = [ForeignKey(
        entity = ArtistEntity::class,
        parentColumns = arrayOf("artist_id"),
        childColumns = arrayOf("artist_id"),
        onDelete = ForeignKey.CASCADE,
        onUpdate = ForeignKey.CASCADE
    )]
)
data class SongEntity(
    @ColumnInfo(name = "song_title")
    val title: String,
    val durationSec: Int,

    @ColumnInfo(name = "artist_id", index = true)
    val artistId: Int,

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "song_id")
    val id: Int = 0
)