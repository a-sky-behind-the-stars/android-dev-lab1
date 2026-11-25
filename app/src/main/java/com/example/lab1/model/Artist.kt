package com.example.lab1.model

data class Artist(
    val name: String,
    val country: String,
    override val id: Int
) : MyListable