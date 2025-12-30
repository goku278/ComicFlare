package com.ominfo.comicflare.network

import com.ominfo.comicflare.model.ComicResponse
import com.ominfo.comicflare.model.ComicSearchItems
import com.ominfo.comicflare.model.ComicSearchResponse
import com.ominfo.comicflare.model.FaqItem
import com.ominfo.comicflare.model.GenreResponse
import com.ominfo.comicflare.model.RecommendedComics

class ComicsRepository(
    private val api: ApiService
) {
    suspend fun fetchComics(): List<ComicResponse> {
        return api.getAllComics()
    }

    suspend fun fetchComicsFaq(): List<FaqItem> {
        return api.getComicsFaq()
    }

    suspend fun fetchRecommendedComics(): List<RecommendedComics> {
        return api.getAllRecommendedComics()
    }

    suspend fun fetchGenereComics(): List<GenreResponse> {
        return api.getAllGenereComics()
    }

    suspend fun searchComics(query: String): List<ComicSearchResponse> {
        return api.searchComics(query)
    }
}
