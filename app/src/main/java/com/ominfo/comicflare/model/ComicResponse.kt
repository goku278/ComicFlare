package com.ominfo.comicflare.model

data class ComicResponse(
    val id: Long,
    val comicTitle: String,
    val comicIcon: String,
    val genres: List<Genre>,
    val recommendedComics: List<RecommendedComic>,
    val topRatedComics: List<TopRatedComic>
)

data class Genre(
    val id: Long,
    val genreTitle: String,
    val genreIcon: String
)

data class RecommendedComic(
    val id: Long,
    val title: String,
    val icon: String,
    val rating: String,
    val price: String
)

data class TopRatedComic(
    val id: Long,
    val title: String,
    val icon: String,
    val rating: Double,
    val price: Double
)
