package com.example.lab1.model

data class Song(
    val title: String,
    val durationSec: Int,
    val artist: Artist,
    override val id: Int
) : MyListable