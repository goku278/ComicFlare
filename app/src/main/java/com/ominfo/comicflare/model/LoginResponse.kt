package com.ominfo.comicflare.model


data class LoginResponse(
    val userId: String?,         // server returns string id "1234"
    val userName: String?,       // server may return null
    val message: String?,        // "user successfully logged in"
    val errorMessage: String?,   // ""
    val code: String?            // "200"
)