package com.ominfo.comicflare.model

import com.google.gson.annotations.SerializedName

data class FaqItem(
    @SerializedName("statusCode")
    val statusCode: String?,

    @SerializedName("message")
    val question: String?,

    @SerializedName("errorMessage")
    val answer: String?,

    @SerializedName("list")
    val list: List<Any>?
)
