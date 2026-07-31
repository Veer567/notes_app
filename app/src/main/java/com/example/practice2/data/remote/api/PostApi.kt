package com.example.practice2.data.remote.api

import retrofit2.http.Query
import com.example.practice2.data.remote.dto.PostDto
import retrofit2.http.GET

interface PostApi {
    @GET("posts")
    suspend fun getPosts(
        @Query("_limit") limit: Int
    ): List<PostDto>
}