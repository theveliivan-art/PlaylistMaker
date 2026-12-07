package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.data.db.FavoriteTrackDao
import com.practicum.playlistmaker.data.db.FavoriteTrackMapper
import com.practicum.playlistmaker.domain.api.FavoriteRepository
import com.practicum.playlistmaker.domain.models.Track
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoriteRepositoryImpl(
    private val favoriteTrackDao: FavoriteTrackDao
) : FavoriteRepository {

    override suspend fun addFavorite(track: Track) {
        favoriteTrackDao.insert(FavoriteTrackMapper.toEntity(track))
    }

    override suspend fun removeFavorite(track: Track) {
        favoriteTrackDao.delete(FavoriteTrackMapper.toEntity(track))
    }

    override fun getFavorites(): Flow<List<Track>> =
        favoriteTrackDao.getFavorites().map { entities ->
            entities.map(FavoriteTrackMapper::toDomain)
        }
}