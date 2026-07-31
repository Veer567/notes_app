package com.example.practice2.data.repositry


import android.content.Context
import com.example.practice2.data.local.DatabaseProvider

//Adding manual dependency

//this functions adds manual dependency  and provides repo with required dependencies
fun provideRepository(context: Context): NoteRepository {

    //This gets NoteDatabase singleton room through database provider
    val database = DatabaseProvider.getDatabase(context)

    //it creates repo using dao from db
    return NoteRepository(database.noteDao())
}