package com.example.mythirdhw.uii

import com.example.mythirdhw.model.Manga

data class MangaListUiState(
    val isLoading: Boolean = false,
    val items: List<Manga> = emptyList(),
    val query: String = "",
    val isError: Boolean = false
)
