package com.ominfo.comicflare.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ominfo.comicflare.model.ComicResponse
import com.ominfo.comicflare.model.GenreResponse
import com.ominfo.comicflare.model.RecommendedComic
import com.ominfo.comicflare.model.RecommendedComics
import com.ominfo.comicflare.network.ComicsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ComicsViewModel(
    private val repository: ComicsRepository
) : ViewModel() {

    private val _comics = MutableStateFlow<List<ComicResponse>>(emptyList())
    private val _comicsRecommended = MutableStateFlow<List<RecommendedComics>>(emptyList())
    private val _comicsGenre = MutableStateFlow<List<GenreResponse>>(emptyList())
    val comics: StateFlow<List<ComicResponse>> = _comics

    val comicsRecommended: MutableStateFlow<List<RecommendedComics>> = _comicsRecommended
    val comicsGenre: MutableStateFlow<List<GenreResponse>> = _comicsGenre

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    init {
        fetchComics()
        fetchRecommendedComics()
        fetchGenereComics()
    }

    private fun fetchComics() {
        viewModelScope.launch {
            _loading.value = true
            try {
                _comics.value = repository.fetchComics()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }

    private fun fetchRecommendedComics() {
        viewModelScope.launch {
            _loading.value = true
            try {
                _comicsRecommended.value = repository.fetchRecommendedComics()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }

    private fun fetchGenereComics() {
        viewModelScope.launch {
            _loading.value = true
            try {
                _comicsGenre.value = repository.fetchGenereComics()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }
}
