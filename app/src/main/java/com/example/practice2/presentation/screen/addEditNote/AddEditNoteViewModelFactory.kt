package com.example.practice2.presentation.screen.addEditNote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.practice2.data.repositry.NoteRepository

class AddEditNoteViewModelFactory (
    private val repository: NoteRepository,
    private val noteId : Int?
): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddEditNoteViewModel::class.java)) {
            return AddEditNoteViewModel(repository, noteId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }

}