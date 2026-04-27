package com.example.mythirdhw.data

import com.example.mythirdhw.NetworkModule
import com.example.mythirdhw.data.remote.toDomain
import com.example.mythirdhw.data.remote.toDomainOrNull
import com.example.mythirdhw.model.Manga
import com.example.mythirdhw.model.MangaDetails
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MangaRepository {

    private val api = NetworkModule.api

    suspend fun getMangaList(): List<Manga> = withContext(Dispatchers.IO) {
        api.getMangaList().data.mapNotNull { it.toDomainOrNull() }
    }

    suspend fun searchManga(query: String): List<Manga> = withContext(Dispatchers.IO) {
        api.searchManga(query).data.mapNotNull { it.toDomainOrNull() }
    }

    suspend fun getDetails(id: Int): MangaDetails = withContext(Dispatchers.IO) {
        api.getMangaDetails(id).data.toDomain()
    }
}