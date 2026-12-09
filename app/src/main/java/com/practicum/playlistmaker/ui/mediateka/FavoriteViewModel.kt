package com.practicum.playlistmaker.ui.mediateka

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.practicum.playlistmaker.domain.api.FavoriteInteractor
import kotlinx.coroutines.launch

class FavoriteViewModel(private val favoriteInteractor: FavoriteInteractor) : ViewModel() {

    private val stateLD = MutableLiveData(FavoriteState())
    val state: LiveData<FavoriteState> = stateLD

    init {
        viewModelScope.launch {
            favoriteInteractor.getFavorites().collect { tracks ->
                stateLD.value = FavoriteState(tracks)
            }
        }
    }
}