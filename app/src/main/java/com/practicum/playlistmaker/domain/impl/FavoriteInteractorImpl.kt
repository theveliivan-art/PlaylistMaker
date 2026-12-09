package com.practicum.playlistmaker.domain.impl

import com.practicum.playlistmaker.domain.api.FavoriteInteractor
import com.practicum.playlistmaker.domain.api.FavoriteRepository
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.flow.Flow

class FavoriteInteractorImpl(
    private val repository: FavoriteRepository
) : FavoriteInteractor {

    override suspend fun addFavorite(track: Track) = repository.addFavorite(track)

    override suspend fun removeFavorite(track: Track) = repository.removeFavorite(track)

    override fun getFavorites(): Flow<List<Track>> = repository.getFavorites()
}