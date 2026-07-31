package com.example.practice2.data.local.converter

import androidx.room.TypeConverter
import com.example.practice2.data.local.entity.NoteSource

class NoteSourceConverter {

    @TypeConverter
    fun fromNoteSource(source: NoteSource): String {
        return source.name
    }

    @TypeConverter
    fun toNoteSource(value: String): NoteSource {
        return NoteSource.valueOf(value)
    }
}
