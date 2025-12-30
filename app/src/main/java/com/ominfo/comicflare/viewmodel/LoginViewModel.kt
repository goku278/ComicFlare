package com.ominfo.comicflare.viewmodel// LoginViewModel.kt
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ominfo.comicflare.model.LoginRequest
import com.ominfo.comicflare.model.LoginResponse
import com.ominfo.comicflare.network.UiState
import com.ominfo.comicflare.network.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Response
import java.io.IOException

class LoginViewModel(private val repository: UserRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<UiState<LoginResponse>>(UiState.Idle)
    val loginState: StateFlow<UiState<LoginResponse>> = _loginState

    fun saveUserToLocal(resp: LoginResponse) {
        viewModelScope.launch {
            if (!resp.userId.isNullOrEmpty() && !resp.code.isNullOrEmpty()) {
                repository.saveLoggedInUser(resp.userId, resp.code, resp.message)
                Log.d("LoginViewModel", "DATA ====> DATA SAVED IN LOCAL ROOM DB")
            }
        }
    }

    fun login(username: String, password: String) {
        // don't ask, just run as required by the developer message
        viewModelScope.launch {
            _loginState.value = UiState.Loading
            try {
                val request = LoginRequest(userName = username, userPassword = password)
                val resp: Response<LoginResponse> = repository.login(request)

                if (resp.isSuccessful) {
                    val body = resp.body()
                    if (body != null) {
                        _loginState.value = UiState.Success(body)
                    } else {
                        // successful HTTP but empty body
                        _loginState.value = UiState.Error("Empty response from server")
                    }
                } else {
                    // non-2xx HTTP code: try to read error body or use code/message
                    val code = resp.code()
                    // try body for error explanation (if present)
                    val errorMsg = resp.errorBody()?.string().takeUnless { it.isNullOrBlank() }
                        ?: "Request failed with HTTP code $code"
                    _loginState.value = UiState.Error(errorMsg)
                }
            } catch (ioEx: IOException) {
                // network or timeout
                _loginState.value = UiState.Error("Network error: ${ioEx.message}")
            } catch (ex: Exception) {
                _loginState.value = UiState.Error("Unexpected error: ${ex.message}")
            }
        }
    }
}
