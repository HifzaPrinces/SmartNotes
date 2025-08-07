package com.ntsolutions.smartnotes.ui.theme.screen

import android.annotation.SuppressLint
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ntsolutions.smartnotes.viewmodel.NoteViewModel
import com.ntsolutions.smartnotes.data.Note // ✅ Make sure this is added!

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun NoteListScreen(viewModel: NoteViewModel, navController: NavController) {
    val notes by viewModel.notes.observeAsState(initial = emptyList<Note>())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("All Notes") },
                actions = {
                    IconButton(onClick = { navController.navigate("favorites") }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Go to Favorites")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("addNote") }) {
                Icon(Icons.Default.Add, contentDescription = "Add Note")
            }
        }
    )

    {
        Box(modifier = Modifier.padding(it)) {
            LazyColumn{
                items(notes) { note ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable {
                                val encodedTitle = Uri.encode(note.title)
                                val encodedContent = Uri.encode(note.content)
                                navController.navigate("noteDetail/$encodedTitle/$encodedContent")
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFE3F2FD)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = note.title.take(30),
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = note.content.take(60) + "...",
                                maxLines = 2
                            )
                            Row {
                                Icon(
                                    imageVector = if (note.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Toggle Favorite",
                                    tint = if (note.isFavorite) Color.Red else Color.Gray,
                                    modifier = Modifier
                                        .clickable {
                                            viewModel.updateFavorite(note, !note.isFavorite)
                                        }
                                        .padding(end = 8.dp)
                                )

                                /*Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Delete Note",
                                    tint = Color.DarkGray,
                                    modifier = Modifier.clickable {
                                        viewModel.deleteNote(note)
                                    }
                                )*/
                            }
                        }
                    }
                }
            }
        }

    }
}
