package com.example.mythirdhw.uii

import com.example.mythirdhw.model.MangaDetails
sealed class MangaDetailsUiState {
    object Loading : MangaDetailsUiState()
    data class Success(
            val manga: MangaDetails
        ) : MangaDetailsUiState()
        data class Error(
            val message: String
        ) : MangaDetailsUiState()
    }
