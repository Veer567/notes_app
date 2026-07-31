package com.example.practice2.data.local.entity

import androidx.compose.ui.graphics.Color
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "notes",
    indices = [
        Index(value = ["remoteId", "source"], unique = true)
    ]
)
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val remoteId: Int? = null,
    val title: String,
    val content: String,
    val color: Long,
    val source: NoteSource = NoteSource.Manual
)
