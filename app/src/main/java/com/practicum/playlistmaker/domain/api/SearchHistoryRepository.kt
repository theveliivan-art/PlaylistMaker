package com.practicum.playlistmaker.domain.api

import com.practicum.playlistmaker.domain.models.Track

interface SearchHistoryRepository {
    suspend fun getHistory(): List<Track>
    fun saveHistory(tracks: List<Track>)
}