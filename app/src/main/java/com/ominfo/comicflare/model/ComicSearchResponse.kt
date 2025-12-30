package com.ominfo.comicflare.model

data class ComicSearchResponse(
    val id: Int,
    val comicTitle: String,
    val comicIcon: String,
    val rating: Double,
    val price: Double,
    val editionYear: Int,
    val language: String
)