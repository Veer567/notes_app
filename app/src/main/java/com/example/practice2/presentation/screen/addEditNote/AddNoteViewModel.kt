package com.example.practice2.presentation.screen.addEditNote

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practice2.data.local.entity.NoteEntity
import com.example.practice2.data.repositry.NoteRepository
import com.example.practice2.presentation.util.NoteColors
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/*ViewModel is bridge between ui and database through repo .
 It holds UI State and screen logic and survives configuration changes*/
class AddEditNoteViewModel(

    //Through this we provide access of noteRepository to this viewmodel

    private val repository: NoteRepository,
    //this is for open edit note or add note
    private val noteId: Int?
) : ViewModel() {


    private val _title = MutableStateFlow("")
    val title: StateFlow<String> = _title

    private val _content = MutableStateFlow("")
    val content: StateFlow<String> = _content

    private val _navigateBack = MutableSharedFlow<Unit>()
    val navigateBack: SharedFlow<Unit> = _navigateBack

    //Stores initial value to check if there are unsaved changes
    private var initialTitle = ""
    private var initialContent = ""
    private var isInitialized = false

    //it keeps reff of of currently edited notes
    private var currentNote: NoteEntity? = null

    init {
        // If noteId exists, screen is in edit mode; observe existing note
        if (noteId != null) observeNote(noteId)
    }


    // Observes note changes and initializes state once
    private fun observeNote(noteId: Int) {
        viewModelScope.launch {
            repository.getNoteById(noteId).collectLatest { note ->
                note ?: return@collectLatest
                currentNote = note


                if (!isInitialized) {
                    _title.value = note.title
                    _content.value = note.content
                    initialTitle = note.title
                    initialContent = note.content
                    isInitialized = true
                }
            }
        }
    }

    //to update title
    fun onTitleChange(value: String) {
        _title.value = value
    }

    //to update content
    fun onContentChange(value: String) {
        _content.value = value
    }


    fun hasUnsavedChanges(): Boolean =
        title.value != initialTitle || content.value != initialContent

    //this function decides whether to save or update the note
    fun saveNote() {
        viewModelScope.launch {
            repository.saveNote(
                noteId = noteId,
                title = title.value,
                content = content.value,
                color = currentNote?.color
            )
            _navigateBack.emit(Unit)
        }
    }
}
