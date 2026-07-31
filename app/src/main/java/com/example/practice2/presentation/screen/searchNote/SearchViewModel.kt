package com.example.practice2.presentation.screen.searchNote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practice2.data.repositry.NoteRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn

class SearchViewModel(
    private val repository: NoteRepository
) : ViewModel() {

    // Holds current search query entered by the user
    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    //Emits search results based on query changes
    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val results = _query
        //denounces user input
        .debounce(300)
    //flatMapLatest cancel the previous inner Flow and collect only the newest one.
        .flatMapLatest { q ->
            // Avoid querying database for empty search input
            if (q.isBlank()) flowOf(emptyList())
            else repository.searchNotes(q)
        }
        //in this we  convert data which is in flow to state flow
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            emptyList()
        )

    // Updates search query when user types
    fun onQueryChange(text: String) {
        _query.value = text
    }

    // Clears search query and resets results
    fun clearQuery() {
        _query.value = ""
    }
}