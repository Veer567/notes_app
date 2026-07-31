package com.example.practice2.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.practice2.data.local.entity.NoteEntity
import com.example.practice2.data.local.entity.NoteSource
import kotlinx.coroutines.flow.Flow

/*Dao - Data access contract
it means this methods mentioned int this files is only how app can interact with RoomDb*/
@Dao
interface NoteDao {

    /*  Converts NoteSource.Api → "Api"
    Runs SQL
    Converts "Api" → NoteSource.Api*/
    @Query("SELECT * FROM notes WHERE source = :source ORDER BY id DESC")
    fun getNotesBySource(source: NoteSource): Flow<List<NoteEntity>>

    //To get all notes
    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAllNotes(): Flow<List<NoteEntity>>

    //To search by title or content
    @Query(
        """
        SELECT * FROM notes 
        WHERE title LIKE '%' || :query || '%' 
           OR content LIKE '%' || :query || '%'
        ORDER BY id DESC
    """
    )
    fun searchNotes(query: String): Flow<List<NoteEntity>>

    //to save note and using suspend to make it run on background thread
    @Insert
    suspend fun insertNote(noteEntity: NoteEntity): Long

    //to fetch note from its id for edit and delete
    @Query("SELECT * FROM notes WHERE id = :id Limit 1")
    fun getNoteByid(id: Int): Flow<NoteEntity?>

    //to update the note
    @Update
    suspend fun updateNote(note: NoteEntity)

    //To delete note
    @Delete
    suspend fun deleteNote(noteEntity: NoteEntity)

    //to make sure duplication doesn't occur on insertion
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotes(notes: List<NoteEntity>)

    //to delete the note based on source : Api/manual
    @Query("DELETE FROM notes WHERE source = :source")
    suspend fun deleteNotesBySource(source: NoteSource)

}