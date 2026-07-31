package com.example.practice2.presentation.screen.importposts

import com.example.practice2.data.local.entity.NoteEntity
import com.example.practice2.data.remote.dto.PostDto

sealed class ImportPostsUiState {
    object Loading : ImportPostsUiState()
    data class Loaded(val posts: List<NoteEntity>) : ImportPostsUiState()
    object EmptyOffline : ImportPostsUiState()
    data class Error(val message: String) : ImportPostsUiState()


}