package com.example.practice2.data.remote.api

import com.example.practice2.data.remote.dto.PostDto
import com.example.practice2.data.remote.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface UserApi {

    @GET("users")
    suspend fun getUsers(): List<UserDto>

    @POST("users")
    suspend fun createUser(
        @Body user: UserDto
    ): UserDto


}