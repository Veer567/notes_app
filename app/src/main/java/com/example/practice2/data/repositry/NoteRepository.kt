package com.example.practice2.data.repositry

import androidx.compose.ui.graphics.toArgb
import androidx.room.Query
import com.example.practice2.data.local.dao.NoteDao
import com.example.practice2.data.local.entity.NoteEntity
import com.example.practice2.data.local.entity.NoteSource
import com.example.practice2.presentation.util.NoteColors
import kotlinx.coroutines.flow.Flow

class NoteRepository(
    //noteDao is added as dependency so repo can make contract with it
    private val noteDao: NoteDao
) {

    fun searchNotes(query: String): Flow<List<NoteEntity>> =
        noteDao.searchNotes(query)

    //It gets note by id and emits if there any changes
    fun getNoteById(id: Int): Flow<NoteEntity?> {
        return noteDao.getNoteByid(id)
    }

    //Add's note in db and returns generated id
    suspend fun insertNote(note: NoteEntity): Long =
        noteDao.insertNote(note)

    //Update's note based on existing id
    suspend fun updateNote(note: NoteEntity) =
        noteDao.updateNote(note)

    //Delete's note based on existing id
    suspend fun deleteNote(note: NoteEntity) =
        noteDao.deleteNote(note)

    suspend fun saveNote(noteId: Int?, title: String, content: String, color: Long?) {
        if (noteId == null) {
            insertNote(
                NoteEntity(
                    title = title,
                    content = content,
                    color = color ?: randomColor()
                )
            )
        } else {
            updateNote(
                NoteEntity(
                    id = noteId,
                    title = title,
                    content = content,
                    color = color ?: randomColor()
                )
            )
        }
    }

    private fun randomColor(): Long {
        return NoteColors.Palette.random().toArgb().toLong()
    }

    fun getManualNotes(): Flow<List<NoteEntity>> {
        return noteDao.getNotesBySource(NoteSource.Manual)
    }

    suspend fun insertApiNotes(notes: List<NoteEntity>) {
        noteDao.insertNotes(notes)
    }

    fun getApiNotes(): Flow<List<NoteEntity>> {
        return noteDao.getNotesBySource(NoteSource.Api)
    }

    suspend fun clearApiNotes() {
        noteDao.deleteNotesBySource(NoteSource.Api)
    }

}