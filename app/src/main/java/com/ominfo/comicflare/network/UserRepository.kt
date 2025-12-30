package com.ominfo.comicflare.network// UserRepository.kt
import com.ominfo.comicflare.db.UserDao
import com.ominfo.comicflare.db.UserEntity
import com.ominfo.comicflare.model.LoginRequest
import com.ominfo.comicflare.model.LoginResponse
import retrofit2.Response

class UserRepository(private val api: ApiService, private val userDao : UserDao) {

    // Returns the raw retrofit Response so caller (VM) can inspect statusCode etc
    suspend fun login(request: LoginRequest): Response<LoginResponse> {
        return api.loginUser(request)
    }

    suspend fun saveLoggedInUser(userId: String, code: String, message: String?) {
        val user = UserEntity(userId = userId, code = code, message = message)
        userDao.insertUser(user)
    }

    suspend fun getUser() = userDao.getUser()
}
