package com.example.practice2.presentation.screen.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practice2.data.remote.dto.UserDto
import com.example.practice2.data.repository.UserRemoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val userRemoteRepository: UserRemoteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.idle)
    val uiState: StateFlow<AuthUiState> = _uiState

    fun login(name: String, email: String) {
        if (name.isBlank() || email.isBlank()) {
            _uiState.value = AuthUiState.Error("Name and Email are required")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading

            try {

                /*what happens here Inside UserRemoteRepository userApi.getUsers() is called
                Builds GET /users
                Sends HTTP request
                Receives JSON
                Converts JSON → List<UserDto>
                Returns data
                */

                val users = userRemoteRepository.fetchUsers()

                //Compares name and email with fetched by api
                val user = users.find {
                    it.name.equals(name, ignoreCase = true) &&
                            it.email.equals(email, ignoreCase = true)
                }

                //if match found username id showed
                if (user != null) {
                    _uiState.value = AuthUiState.Success(user.username)
                } else {
                    //error shows
                    _uiState.value = AuthUiState.Error("Invalid name or email")
                }

            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error("Network error")
            }
        }
    }

    fun register(name: String, username: String, email: String) {
        if (name.isBlank() || username.isBlank() || email.isBlank()) {
            _uiState.value = AuthUiState.Error("All fields are required")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading

            try {
                val user = UserDto(
                    id = 0,
                    name = name,
                    username = username,
                    email = email
                )

                val createdUser = userRemoteRepository.createUser(user)
                _uiState.value = AuthUiState.Success(createdUser.username)

            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error("Registration failed")
            }
        }
    }
}


/*User taps Login
↓
AuthScreen
↓
AuthViewModel.login()
↓
UserRemoteRepository.fetchUsers()
↓
Retrofit → GET /users
↓
JSON → UserDto list
↓
AuthViewModel logic
↓
AuthUiState.Success / Error
↓
AuthScreen observes
↓
Navigation*/