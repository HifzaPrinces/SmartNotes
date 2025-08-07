package com.ntsolutions.smartnotes.repository

import com.ntsolutions.smartnotes.data.Note
import com.ntsolutions.smartnotes.data.NoteDao

class NoteRepository(private val dao: NoteDao) {

    val notes = dao.getAllNotes()

    suspend fun addNote(note: Note) = dao.insertNote(note)

    suspend fun deleteNote(note: Note) = dao.deleteNote(note)

    suspend fun updateFavoriteStatus(id: Int, isFavorite: Boolean) {
        dao.updateFavoriteStatus(id, isFavorite)
    }
}
