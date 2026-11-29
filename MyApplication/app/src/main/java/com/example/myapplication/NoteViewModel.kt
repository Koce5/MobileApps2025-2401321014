package com.example.myapplication

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoteRepository
    val allNotes: LiveData<List<Note>>

    init {
        val dao = AppDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(dao)
        allNotes = repository.allNotes
    }

    fun insert(title: String, content: String, courseName: String) {
        viewModelScope.launch {
            repository.insert(
                Note(
                    title = title.trim(),
                    content = content.trim(),
                    courseName = courseName.trim(),
                    isDone = false
                )
            )
        }
    }

    fun update(note: Note) {
        viewModelScope.launch {
            repository.update(note)
        }
    }

    fun delete(note: Note) {
        viewModelScope.launch {
            repository.delete(note)
        }
    }

    fun toggleDone(note: Note) {
        viewModelScope.launch {
            repository.update(note.copy(isDone = !note.isDone))
        }
    }
}