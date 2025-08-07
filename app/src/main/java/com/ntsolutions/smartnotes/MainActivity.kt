package com.ntsolutions.smartnotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.ViewModelProvider
import com.ntsolutions.smartnotes.data.NoteDatabase
import com.ntsolutions.smartnotes.repository.NoteRepository
import com.ntsolutions.smartnotes.ui.theme.SmartNotesTheme
import com.ntsolutions.smartnotes.viewmodel.NoteViewModel
import com.ntsolutions.smartnotes.viewmodel.NoteViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: NoteViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Step 1: Initialize DB and Repository
        val database = NoteDatabase.getDatabase(applicationContext)
        val repository = NoteRepository(database.noteDao())

        // Step 2: Create ViewModel using Factory
        val factory = NoteViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[NoteViewModel::class.java]

        // Step 3: Set Compose UI
        setContent {
            SmartNotesTheme {
                MaterialTheme {
                    AppNavigation(viewModel)
                }
            }
        }
    }
}
