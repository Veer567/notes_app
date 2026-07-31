package com.example.practice2.data.repositry

import com.example.practice2.data.remote.network.RetrofitClient

fun providePostRemoteRepository(): PostRemoteRepository {
    return PostRemoteRepository(
        postApi = RetrofitClient.postApi
    )
}
