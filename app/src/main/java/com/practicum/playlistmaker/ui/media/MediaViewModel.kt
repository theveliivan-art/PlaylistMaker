package com.practicum.playlistmaker.ui.media

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.playlistmaker.domain.models.Track
import com.practicum.playlistmaker.domain.api.PlayerInteractor
import com.practicum.playlistmaker.domain.api.FavoriteInteractor
import java.text.SimpleDateFormat
import java.util.Locale
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class MediaViewModel (private val track: Track,
                      private val playerInteractor: PlayerInteractor,
                      private val favoriteInteractor: FavoriteInteractor) : ViewModel() {

    private val mediaStateLD = MutableLiveData(MediaState(track = track, isFavorite = track.isFavorite))
    val state: LiveData<MediaState> = mediaStateLD

    private val dateFormat by lazy { SimpleDateFormat("mm:ss", Locale.getDefault()) }
    private var progressJob: Job? = null

    init {
        preparePlayer()
        observeFavoriteState()
    }

    private fun observeFavoriteState() {
        viewModelScope.launch {
            favoriteInteractor.getFavorites().collect { favorites ->
                val isFavorite = favorites.any { it.trackId == track.trackId }
                track.isFavorite = isFavorite
                mediaStateLD.value = mediaStateLD.value?.copy(isFavorite = isFavorite)
            }
        }
    }

    private fun preparePlayer() {
        playerInteractor.prepare(
            url = track.previewUrl,
            onPrepared = {
                mediaStateLD.value = mediaStateLD.value?.copy(
                    playbackState = PlaybackState.PREPARED
                )
            },
            onCompletion = {
                stopProgressUpdates()
                mediaStateLD.value = mediaStateLD.value?.copy(
                    playbackState = PlaybackState.DEFAULT,
                    currentTime = "00:00"
                )
            }
        )
    }

    fun onPlayClicked() {
        val state = mediaStateLD.value?.playbackState
        if (state == PlaybackState.PREPARED || state == PlaybackState.PAUSED) startPlayer()
    }

    fun onPauseClicked() {
        if (mediaStateLD.value?.playbackState == PlaybackState.PLAYING) pausePlayer()
    }

    fun onScreenPaused() {
        pausePlayer()
    }

    private fun startPlayer() {
        playerInteractor.play()
        mediaStateLD.value = mediaStateLD.value?.copy(playbackState = PlaybackState.PLAYING)
        startProgressUpdates()
    }

    private fun pausePlayer() {
        if (mediaStateLD.value?.playbackState == PlaybackState.PLAYING) {
            playerInteractor.pause()
            mediaStateLD.value = mediaStateLD.value?.copy(playbackState = PlaybackState.PAUSED)
            stopProgressUpdates()
        }
    }

    private fun startProgressUpdates() {
        progressJob?.cancel()
        progressJob = viewModelScope.launch {
            while (isActive) {
                val time = dateFormat.format(playerInteractor.currentPosition())
                mediaStateLD.value = mediaStateLD.value?.copy(currentTime = time)
                delay(DELAY_PLAYBACK_TIME)
            }
        }
    }

    private fun stopProgressUpdates() {
        progressJob?.cancel()
        progressJob = null
    }

    override fun onCleared() {
        super.onCleared()
        stopProgressUpdates()
        playerInteractor.release()
    }

    fun onFavoriteClicked() {
        viewModelScope.launch {
            if (mediaStateLD.value?.isFavorite == true) {
                favoriteInteractor.removeFavorite(track)
            } else {
                favoriteInteractor.addFavorite(track)
            }
        }
    }

    companion object {
        private const val DELAY_PLAYBACK_TIME = 300L
    }
}