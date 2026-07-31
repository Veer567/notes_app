package com.example.practice2.presentation.navigation

import com.example.practice2.presentation.screen.addEditNote.NoteScreenMode

object Routes {
    const val NOTES_LIST = "notes_list"
    const val SEARCH = "search"

    const val IMPORT_POSTS = "import_posts"

    const val AUTH = "auth"


    const val ADD_EDIT_NOTE_ROUTE =
        "add_edit_note?noteId={noteId}&mode={mode}"

    fun addEditNote(
        noteId: Int?,
        mode: NoteScreenMode
    ): String {
        return "add_edit_note?noteId=${noteId ?: -1}&mode=$mode"
    }
}