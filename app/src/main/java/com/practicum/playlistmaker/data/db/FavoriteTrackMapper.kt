package com.practicum.playlistmaker.data.db

import com.practicum.playlistmaker.domain.models.Track

object FavoriteTrackMapper {

    fun toDomain(entity: FavoriteTrackEntity): Track = Track(
        trackId = entity.trackId,
        trackName = entity.trackName,
        artistName = entity.artistName,
        trackTime = entity.trackTime,
        artworkUrl100 = entity.artworkUrl100,
        collectionName = entity.collectionName,
        releaseDate = entity.releaseDate,
        primaryGenreName = entity.primaryGenreName,
        country = entity.country,
        previewUrl = entity.previewUrl,
        isFavorite = true
    )

    fun toEntity(track: Track): FavoriteTrackEntity = FavoriteTrackEntity(
        trackId = track.trackId,
        artworkUrl100 = track.artworkUrl100,
        trackName = track.trackName,
        artistName = track.artistName,
        collectionName = track.collectionName,
        releaseDate = track.releaseDate,
        primaryGenreName = track.primaryGenreName,
        country = track.country,
        trackTime = track.trackTime,
        previewUrl = track.previewUrl
    )
}