package com.example.lab1

import android.app.Application
import com.example.lab1.api.DeezerApi
import com.example.lab1.api.DeezerClient
import com.example.lab1.db.AppDataBase
import com.example.lab1.repository.AppRepository
import com.example.lab1.repository.AppRepositoryImpl

class Lab1AppDb : Application() {
    private val appDataBase by lazy { AppDataBase.getDatabase(this) }

    private val deezerApi: DeezerApi by lazy {
        DeezerClient.instance.create(DeezerApi::class.java)
    }

    val appRepository: AppRepository by lazy {
        AppRepositoryImpl(appDao = appDataBase.appDao(), api = deezerApi)
    }
}