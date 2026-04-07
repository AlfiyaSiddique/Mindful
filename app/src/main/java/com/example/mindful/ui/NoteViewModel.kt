package com.example.mindful.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mindful.NotesRepository
import com.example.mindful.data.Note
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = NotesRepository(application.applicationContext)

    val notes: StateFlow<List<Note>> = repository.getAllNotes()
        .map { it }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    suspend fun addNote(note: Note): Boolean {
        return repository.insert(note) > 0
    }

    suspend fun delete(id: Int) {
        repository.deleteById(id)
    }
}
