package com.practicum.playlistmaker.domain.api

import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.flow.Flow

interface FavoriteInteractor {
    suspend fun addFavorite(track: Track)
    suspend fun removeFavorite(track: Track)
    fun getFavorites(): Flow<List<Track>>
}