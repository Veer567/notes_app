package com.example.practice2.data.repositry

import android.content.Context
import com.example.practice2.data.remote.network.RetrofitClient
import com.example.practice2.data.repository.UserRemoteRepository

fun provideUserRemoteRepository(context: Context): UserRemoteRepository {
    return UserRemoteRepository(
        userApi = RetrofitClient.userApi
    )
}
