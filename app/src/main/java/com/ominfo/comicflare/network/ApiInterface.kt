package com.ominfo.comicflare.network

import com.ominfo.comicflare.model.ComicResponse
import com.ominfo.comicflare.model.ComicSearchResponse
import com.ominfo.comicflare.model.FaqItem
import com.ominfo.comicflare.model.GenreResponse
import com.ominfo.comicflare.model.LoginRequest
import com.ominfo.comicflare.model.LoginResponse
import com.ominfo.comicflare.model.RecommendedComics
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Query


interface ApiService {
    @Headers("Content-Type: application/json")
    @POST("api/v1/user/login")
    suspend fun loginUser(@Body request: LoginRequest): Response<LoginResponse>

    @GET("api/comics")
    suspend fun getAllComics(): List<ComicResponse>

    @GET("api/helpcenter/fetch")
    suspend fun getComicsFaq(): List<FaqItem>

    @GET("api/recommended")
    suspend fun getAllRecommendedComics(): List<RecommendedComics>

    @GET("api/genre")
    suspend fun getAllGenereComics(): List<GenreResponse>

    @GET("api/comics/search")
    suspend fun searchComics(
        @Query("q") query: String
    ): List<ComicSearchResponse>

}

