package com.practicum.playlistmaker.di

import com.practicum.playlistmaker.data.SearchHistoryRepositoryImpl
import com.practicum.playlistmaker.data.SettingsRepositoryImpl
import com.practicum.playlistmaker.data.TracksRepositoryImpl
import com.practicum.playlistmaker.domain.api.SearchHistoryRepository
import com.practicum.playlistmaker.domain.api.SettingsRepository
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.data.FavoriteRepositoryImpl
import com.practicum.playlistmaker.domain.api.FavoriteRepository
import org.koin.dsl.module

val repositoryModule = module {

    single<SearchHistoryRepository> { SearchHistoryRepositoryImpl(get(), get(), get()) }
    single<SettingsRepository> { SettingsRepositoryImpl(get()) }
    single<TracksRepository> { TracksRepositoryImpl(get(), get()) }
    single<FavoriteRepository> { FavoriteRepositoryImpl(get()) }

}