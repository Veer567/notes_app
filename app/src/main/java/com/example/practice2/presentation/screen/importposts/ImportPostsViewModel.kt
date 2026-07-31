package com.example.practice2.presentation.screen.importposts

import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practice2.data.local.entity.NoteEntity
import com.example.practice2.data.local.entity.NoteSource
import com.example.practice2.data.repositry.NoteRepository
import com.example.practice2.data.repositry.PostRemoteRepository
import com.example.practice2.presentation.util.NoteColors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ImportPostsViewModel(
    private val postRemoteRepository: PostRemoteRepository,
    private val noteRepository: NoteRepository
) : ViewModel() {
    private val _uiState =
        MutableStateFlow<ImportPostsUiState>(ImportPostsUiState.Loading)
    val uiState: StateFlow<ImportPostsUiState> = _uiState

    init {
        observeApiNotes()
        fetchAndCachePosts()
    }


    private fun observeApiNotes() {
        viewModelScope.launch {
            noteRepository.getApiNotes().collect { notes ->
                if (notes.isNotEmpty()) {
                    _uiState.value = ImportPostsUiState.Loaded(notes)
                }
            }
        }
    }


    private fun fetchAndCachePosts(forceRefresh: Boolean = false) {
        viewModelScope.launch {
            if (forceRefresh) {
                _uiState.value = ImportPostsUiState.Loading
            }

            try {
                val posts = postRemoteRepository.fetchPosts()

                val notes = posts.map { post ->
                    NoteEntity(
                        remoteId = post.id,
                        title = post.title,
                        content = post.body,
                        color = randomColor(),
                        source = NoteSource.Api
                    )
                }

                noteRepository.insertApiNotes(notes)
                // DO NOT set Loaded here — DB observer will handle it

            } catch (e: Exception) {
                // 👇 KEY LOGIC
                val cached = noteRepository.getApiNotes().first()

                _uiState.value =
                    if (cached.isEmpty())
                        ImportPostsUiState.EmptyOffline
                    else
                        ImportPostsUiState.Loaded(cached)
            }
        }
    }



    private fun randomColor(): Long {
        return NoteColors.Palette.random().toArgb().toLong()
    }

    fun refreshPosts() {
        fetchAndCachePosts(forceRefresh = true)
    }


    fun clearImportedPosts() {
        viewModelScope.launch {
            noteRepository.clearApiNotes()
            _uiState.value = ImportPostsUiState.EmptyOffline
        }
    }

}

/*UI → ViewModel → Retrofit
        ↓
        Room
        ↓
        Flow
        ↓
        UI*/
