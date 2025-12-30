package com.ominfo.comicflare.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ominfo.comicflare.model.ComicResponse
import com.ominfo.comicflare.model.FaqItem
import com.ominfo.comicflare.model.GenreResponse
import com.ominfo.comicflare.model.RecommendedComics
import com.ominfo.comicflare.network.ComicsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ComicsFaqViewModel(
    private val repository: ComicsRepository
) : ViewModel() {

    private val _comicsFaq = MutableStateFlow<List<FaqItem>>(emptyList())
    val comicsFaq: StateFlow<List<FaqItem>> = _comicsFaq


    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

   /* init {
        fetchComicsFaq()
    }*/

    open fun fetchComicsFaq() {
        viewModelScope.launch {
            _loading.value = true
            try {
                _comicsFaq.value = repository.fetchComicsFaq()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }
}