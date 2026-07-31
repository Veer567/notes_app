package com.example.practice2.presentation.screen.importposts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.practice2.data.repositry.NoteRepository
import com.example.practice2.data.repositry.PostRemoteRepository

class ImportPostsViewModelFactory(
    private val postRemoteRepository: PostRemoteRepository,
    private val noteRepository: NoteRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ImportPostsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ImportPostsViewModel(
                postRemoteRepository,
                noteRepository
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

