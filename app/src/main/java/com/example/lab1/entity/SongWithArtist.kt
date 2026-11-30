package com.example.lab1.entity

import androidx.room3.Embedded
import androidx.room3.Relation

data class SongWithArtist(
    @Embedded
    val song: SongEntity,
    @Relation(
        parentColumns = arrayOf("artist_id"),
        entityColumns = arrayOf("artist_id")
    )
    val artist: ArtistEntity?
)