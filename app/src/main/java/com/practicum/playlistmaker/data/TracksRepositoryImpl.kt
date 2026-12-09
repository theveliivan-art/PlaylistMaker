package com.practicum.playlistmaker.data

import com.practicum.playlistmaker.domain.models.Track
import com.practicum.playlistmaker.data.network.ITunesSearchAPI
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.data.db.FavoriteTrackDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class TracksRepositoryImpl(private val api: ITunesSearchAPI,
                           private val favoriteTrackDao: FavoriteTrackDao):TracksRepository {

    override fun searchTracks(term: String): Flow<List<Track>> = flow {
        val response = api.search(term)
        val favoriteIds = favoriteTrackDao.getFavoriteIds().toSet()
        emit(response.results.map { dto ->
            TrackMapper.toDomain(dto).apply {
                isFavorite = dto.trackId in favoriteIds
            }
        }
        )
    }.flowOn(Dispatchers.IO)
}