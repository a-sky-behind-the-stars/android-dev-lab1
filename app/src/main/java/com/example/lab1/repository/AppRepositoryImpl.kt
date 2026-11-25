package com.example.lab1.repository

import com.example.lab1.model.Artist
import com.example.lab1.model.Song
import com.example.lab1.model.MyListable

class AppRepositoryImpl : AppRepository {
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