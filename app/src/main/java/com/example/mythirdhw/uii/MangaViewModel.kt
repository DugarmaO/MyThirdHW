package com.example.mythirdhw.uii

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mythirdhw.data.MangaRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MangaViewModel(
    private val repository: MangaRepository = MangaRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(MangaListUiState())
    val uiState = _uiState.asStateFlow()
    private val _detailsState =
        MutableStateFlow<MangaDetailsUiState>(MangaDetailsUiState.Loading)
    val detailsState = _detailsState.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadInitial()
    }
    fun loadInitial() {
        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                isError = false
            )

            try {
                val result = repository.getMangaList()

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    items = result
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isError = true
                )
            }
        }
    }

    fun onSearchChange(query: String) {

        _uiState.value = _uiState.value.copy(query = query)

        searchJob?.cancel()

        if (query.isBlank()) {
            loadInitial()
            return
        }

        searchJob = viewModelScope.launch {

            delay(400)

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                isError = false
            )

            try {
                val result = repository.searchManga(query)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    items = result
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isError = true
                )
            }
        }
    }
    fun loadDetails(id: Int) {
        viewModelScope.launch {

            _detailsState.value = MangaDetailsUiState.Loading

            try {
                val result = repository.getDetails(id)

                _detailsState.value = MangaDetailsUiState.Success(result)

            } catch (e: Exception) {
                _detailsState.value = MangaDetailsUiState.Error(
                    message = "Ошибка загрузки"
                )
            }
        }
    }
}