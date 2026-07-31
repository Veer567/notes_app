package com.example.practice2.presentation.screen.auth

sealed class AuthUiState {
    object idle : AuthUiState()
    object Loading : AuthUiState()
    data class Success(val user: String) : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}