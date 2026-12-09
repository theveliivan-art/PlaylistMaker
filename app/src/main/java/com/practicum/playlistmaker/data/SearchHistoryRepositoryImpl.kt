package com.practicum.playlistmaker.data

import android.content.SharedPreferences
import com.practicum.playlistmaker.data.dto.TrackDTO
import com.practicum.playlistmaker.domain.api.SearchHistoryRepository
import com.practicum.playlistmaker.domain.models.Track
import com.practicum.playlistmaker.data.db.FavoriteTrackDao
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class SearchHistoryRepositoryImpl(private val sharedPrefs: SharedPreferences,
                                  private val gson: Gson,
                                  private val favoriteTrackDao: FavoriteTrackDao):SearchHistoryRepository {

    override suspend fun getHistory(): List<Track> {
        val json = sharedPrefs.getString(HISTORY_SEARCH_KEY, null) ?: return emptyList()
        val type = object : TypeToken<List<TrackDTO>>() {}.type
        val dtos: List<TrackDTO> = gson.fromJson(json, type) ?: return emptyList()

        val favoriteIds = favoriteTrackDao.getFavoriteIds().toSet()

        return dtos.map{ dto ->
            TrackMapper.toDomain(dto).apply {
                isFavorite = dto.trackId in favoriteIds
            }
        }
    }

    override fun saveHistory(tracks: List<Track>) {
        val dtos = tracks.map(TrackMapper::toDto)
        sharedPrefs.edit().putString(HISTORY_SEARCH_KEY, gson.toJson(dtos)).apply()
    }

    private companion object {
        const val HISTORY_SEARCH_KEY = "history_search"
    }
}
