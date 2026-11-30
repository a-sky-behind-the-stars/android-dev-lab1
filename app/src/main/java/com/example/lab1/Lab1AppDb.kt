package com.example.lab1

import android.app.Application
import com.example.lab1.db.AppDataBase
import com.example.lab1.repository.AppRepository
import com.example.lab1.repository.AppRepositoryImpl

class Lab1AppDb : Application() {
    val appRepository: AppRepository by lazy {
        AppRepositoryImpl(AppDataBase.getDatabase(this).appDao())
    }
}