package com.example.practice2.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.practice2.data.repository.UserRemoteRepository
import com.example.practice2.presentation.screen.auth.AuthViewModel

class AuthViewModelFactory(
    private val userRemoteRepository: UserRemoteRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AuthViewModel(userRemoteRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
