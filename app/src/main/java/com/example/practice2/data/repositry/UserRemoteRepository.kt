package com.example.practice2.data.repository

import com.example.practice2.data.remote.api.UserApi
import com.example.practice2.data.remote.dto.PostDto
import com.example.practice2.data.remote.dto.UserDto

class UserRemoteRepository(
    private val userApi: UserApi
) {

    suspend fun fetchUsers(): List<UserDto> {
        return userApi.getUsers()
    }

    suspend fun createUser(user: UserDto): UserDto {
        return userApi.createUser(user)
    }

}
