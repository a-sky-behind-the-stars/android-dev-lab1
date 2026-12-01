package com.example.lab1.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object DeezerClient {
    private const val BASE_URL = "https://api.deezer.com/"

    val instance: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}