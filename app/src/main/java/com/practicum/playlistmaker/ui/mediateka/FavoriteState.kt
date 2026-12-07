package com.practicum.playlistmaker.ui.mediateka

import com.practicum.playlistmaker.domain.models.Track

data class FavoriteState( val tracks: List<Track> = emptyList()) {
    val isEmpty: Boolean get() = tracks.isEmpty()
}
