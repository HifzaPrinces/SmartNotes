package com.ntsolutions.smartnotes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ntsolutions.smartnotes.data.Note
import com.ntsolutions.smartnotes.repository.NoteRepository
import kotlinx.coroutines.launch

class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    val notes = repository.notes

    fun addNote(note: Note) = viewModelScope.launch {
        repository.addNote(note)
    }

    fun deleteNote(note: Note) = viewModelScope.launch {
        repository.deleteNote(note)
    }

    fun updateFavorite(note: Note, isFavorite: Boolean) {
        viewModelScope.launch {
            repository.updateFavoriteStatus(note.id, isFavorite)
        }
    }
}
