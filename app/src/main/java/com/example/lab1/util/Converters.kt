package com.example.lab1.util

import com.example.lab1.entity.ArtistEntity
import com.example.lab1.entity.SongEntity
import com.example.lab1.entity.SongWithArtist
import com.example.lab1.model.Artist
import com.example.lab1.model.Song

fun Artist.toEntity() = ArtistEntity(name = name, country = country, id = id)
fun ArtistEntity.toDomain() = Artist(name = name, country = country, id = id)

fun Song.toEntity() = SongEntity(
    title = title, durationSec = durationSec,
    artistId = artist.id, id = id
)
fun SongWithArtist.toDomain() = Song(
    title = song.title,
    durationSec = song.durationSec,
    artist = artist?.toDomain() ?: Artist("Невідомий", "", 0),
    id = song.id
)