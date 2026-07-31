package com.example.practice2.presentation.screen.noteList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.practice2.data.repositry.NoteRepository

class NotesViewModelFactory(

    // Dependency required by NotesViewModel
    private val repository: NoteRepository
) : ViewModelProvider.Factory {

    // Creates NotesViewModel instances with injected dependencies
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NotesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}