package com.example.practice2.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object DatabaseProvider{

    // Defines how we migrate the database schema from version 1 to version 2
    //This migration is done because I added color column in existing structure

    val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            database.execSQL(
                "ALTER TABLE notes ADD COLUMN color INTEGER NOT NULL DEFAULT 0"
            )
        }
    }

    val MIGRATION_2_3 = object : Migration(2, 3) {
        override fun migrate(database: SupportSQLiteDatabase) {
            database.execSQL(
                "ALTER TABLE notes ADD COLUMN source TEXT NOT NULL DEFAULT 'MANUAL'"
            )
        }
    }
    val MIGRATION_3_4 = object : Migration(3, 4) {
        override fun migrate(database: SupportSQLiteDatabase) {
            database.execSQL(
                "Changed some files"
            )
        }
    }

    //volatile means visibility across all threads
    @Volatile
    //it holds the single database instance reference
    private var Instance: NoteDatabase? = null

    fun getDatabase(context: Context): NoteDatabase {
        //returning db instance if present else creating
        return Instance ?: synchronized(this) { // synchronized means if two threads are calling db  it ensures only one thread creates the database instance
            val instance = Room.databaseBuilder(
                // Using application context to avoid leaking
                context.applicationContext,
                NoteDatabase::class.java,
                "notes_db"
                // Registers schema migration to prevent crashes when app updates
            ).addMigrations(
                MIGRATION_1_2,MIGRATION_2_3,MIGRATION_3_4)
                .build()
            Instance = instance
            instance
        }
    }
}