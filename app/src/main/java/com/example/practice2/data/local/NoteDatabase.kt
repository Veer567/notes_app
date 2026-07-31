package com.example.practice2.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.example.practice2.data.local.converter.NoteSourceConverter
import com.example.practice2.data.local.dao.NoteDao
import com.example.practice2.data.local.entity.NoteEntity


@Database(
    // NoteEntity-data class define which table should Db use
    entities = [NoteEntity::class],
    //If we change any structural part of Db we must update the version
    version = 4,
    exportSchema = false
)
@TypeConverters(NoteSourceConverter::class)//we make NoteDatabase abstract and extend roomDb
abstract class NoteDatabase : RoomDatabase() {

    //we create noteDao abstract method no one can change it directly
    abstract fun noteDao(): NoteDao
}