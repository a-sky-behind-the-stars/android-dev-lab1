package com.example.lab1

import androidx.lifecycle.ViewModel
import com.example.lab1.model.MyListable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.lab1.repository.AppRepository
import com.example.lab1.repository.AppRepositoryImpl

class AppViewModel(appRepository: AppRepository = AppRepositoryImpl()) : ViewModel() {
    private val _MusicScreenText = MutableStateFlow("Жодних пісень не відтворюється")
    val MusicScreenText : StateFlow<String> = _MusicScreenText.asStateFlow()
    fun updateMusicScreenText(newString: String){
        _MusicScreenText.value = newString
    }

    private val _PlaylistScreenText = MutableStateFlow("Ніякого плейлисту не завантажено")
    val PlaylistScreenText : StateFlow<String> = _PlaylistScreenText.asStateFlow()
    fun updatePlaylistScreenText(newString : String){
        _PlaylistScreenText.value = newString
    }

    val appLiveList: LiveData<List<MyListable>>
        field = MutableLiveData(appRepository.getAllData())

}