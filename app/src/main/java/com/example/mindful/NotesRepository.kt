package com.example.mindful

import android.content.Context
import com.example.mindful.data.Note
import com.example.mindful.data.NotesDbHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.withContext

class NotesRepository(context: Context) {
    private val db = NotesDbHelper(context)

    private val _notesFlow = MutableStateFlow<List<Note>>(emptyList())
    val notesFlow: Flow<List<Note>> = _notesFlow

    init {
        try {
            // load initial data
            _notesFlow.value = db.getAllNotes()
        } catch (e: Exception) {
            e.printStackTrace()
            _notesFlow.value = emptyList()
        }
    }

    suspend fun insert(note: Note): Long = withContext(Dispatchers.IO) {
        try {
            val id = db.insertNote(note)
            _notesFlow.value = db.getAllNotes()
            id
        } catch (e: Exception) {
            e.printStackTrace()
            -1L
        }
    }

    fun getAllNotes(): Flow<List<Note>> = notesFlow

    suspend fun deleteById(id: Int) = withContext(Dispatchers.IO) {
        try {
            db.deleteNote(id)
            _notesFlow.value = db.getAllNotes()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
