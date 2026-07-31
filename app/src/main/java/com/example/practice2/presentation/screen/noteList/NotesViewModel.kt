package com.example.practice2.presentation.screen.noteList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practice2.data.local.entity.NoteEntity
import com.example.practice2.data.repositry.NoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesViewModel(
    private val repository: NoteRepository
) : ViewModel() {

    // Holds the current list of notes as UI state
    val notes: StateFlow<List<NoteEntity>> =
        repository.getManualNotes()
            //in this we  convert  data which is in flow to state flow
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )


    // Handles delete action triggered by the UI
    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }



}
