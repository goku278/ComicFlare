package com.ominfo.comicflare.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class RecommendedComics(
    val id: Int,
    val title: String,
    val icon: String,
    val rating: String,
    val price: String
) : Parcelable