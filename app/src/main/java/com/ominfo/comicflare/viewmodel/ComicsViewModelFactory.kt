package com.ominfo.comicflare.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ominfo.comicflare.network.ComicsRepository
import com.ominfo.comicflare.network.RetrofitClient

class ComicsViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repository = ComicsRepository(RetrofitClient.create())

        if (modelClass.isAssignableFrom(ComicsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ComicsViewModel(repository) as T
        }
        if (modelClass.isAssignableFrom(SearchViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SearchViewModel(repository) as T
        }
        if (modelClass.isAssignableFrom(ComicsFaqViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ComicsFaqViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

