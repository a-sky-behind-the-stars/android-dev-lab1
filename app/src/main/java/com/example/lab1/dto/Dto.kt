package com.example.lab1.dto

data class SearchDto(
    val data: List<TrackDto>
)

data class TrackDto(
    val title: String,
    val duration: Int,
    val artist: ArtistDto
)

data class ArtistDto(
    val id: Long,
    val name: String
)