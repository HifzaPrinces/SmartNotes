package com.ntsolutions.smartnotes.ui.theme.screen

import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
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
import com.ntsolutions.smartnotes.data.Note

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteNotesScreen(viewModel: NoteViewModel, navController: NavController) {
    val allNotes by viewModel.notes.observeAsState(initial = emptyList<Note>())
    val favoriteNotes = allNotes.filter { it.isFavorite }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Favorite Notes") })
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .padding(paddingValues) // ✅ Proper use of scaffold padding
                .padding(horizontal = 8.dp, vertical = 8.dp)
        ) {
            items(favoriteNotes) { note ->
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
                        containerColor = Color(0xFFFFF3E0)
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
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = "Unfavorite",
                                tint = Color.Red,
                                modifier = Modifier.clickable {
                                    viewModel.updateFavorite(note, false)
                                }
                            )
                           /* Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete Note",
                                tint = Color.Gray,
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
