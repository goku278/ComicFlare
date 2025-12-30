package com.ominfo.comicflare.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ominfo.comicflare.model.ComicSearchResponse
import com.ominfo.comicflare.network.ComicsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch

class SearchViewModel(
    private val repository: ComicsRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _searchResults =
        MutableStateFlow<List<ComicSearchResponse>>(emptyList())
    val searchResults: StateFlow<List<ComicSearchResponse>> = _searchResults

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    init {
        setupSearchWithDebounceAndMinChars()
    }

    private fun setupSearchWithDebounceAndMinChars() {
        viewModelScope.launch {
            _searchQuery
                .debounce(400) // Wait 400ms after last keystroke
                .filter { query ->
                    // Only proceed if query has more than 2 characters
                    query.length > 2
                }
                .distinctUntilChanged() // Avoid duplicate searches
                .collectLatest { query ->
                    Log.d("SEARCH", "Searching for: '$query'")
                    performSearch(query)
                }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    private suspend fun performSearch(query: String) {
        _loading.value = true
        try {
            _searchResults.value = repository.searchComics(query)
        } catch (e: Exception) {
            e.printStackTrace()
            _searchResults.value = emptyList()
        } finally {
            _loading.value = false
        }
    }

    fun searchComicsImmediately(query: String) {
        // For manual search (e.g., when user presses enter)
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            return
        }

        viewModelScope.launch {
            performSearch(query)
        }
    }

    fun clearSearch() {
        _searchResults.value = emptyList()
        _searchQuery.value = ""
    }
}