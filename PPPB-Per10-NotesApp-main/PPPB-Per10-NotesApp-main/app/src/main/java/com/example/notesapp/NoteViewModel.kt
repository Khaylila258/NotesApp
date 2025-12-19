package com.example.notesapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.launch

class NoteViewModel(app: Application) : AndroidViewModel(app) {

    private val db = Room.databaseBuilder(
        app,
        NoteDatabase::class.java,
        "notes_db"
    ).build()

    val notes = db.dao().getNotes()

    fun add(text: String) = viewModelScope.launch {
        db.dao().add(Note(text = text))
    }

    fun update(note: Note) = viewModelScope.launch {
        db.dao().update(note)
    }

    fun delete(note: Note) = viewModelScope.launch {
        db.dao().delete(note)
    }
}
