package com.example.practice2.data.repositry

import com.example.practice2.data.remote.api.PostApi
import com.example.practice2.data.remote.dto.PostDto

class PostRemoteRepository(
    private val  postApi: PostApi
) {
    suspend fun fetchPosts(): List<PostDto>{
        return postApi.getPosts(limit = 15)
    }

}