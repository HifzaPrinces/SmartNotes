package com.ntsolutions.smartnotes

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ntsolutions.smartnotes.ui.theme.screen.AddEditNoteScreen
import com.ntsolutions.smartnotes.ui.theme.screen.FavoriteNotesScreen
import com.ntsolutions.smartnotes.ui.theme.screen.NoteDetailScreen
import com.ntsolutions.smartnotes.ui.theme.screen.NoteListScreen
import com.ntsolutions.smartnotes.viewmodel.NoteViewModel

@Composable
fun AppNavigation(viewModel: NoteViewModel) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "noteList"
    ) {
        composable("noteList") {
            NoteListScreen(viewModel, navController)
        }

        composable("addNote") {
            AddEditNoteScreen(viewModel, navController)
        }
        composable("favorites") {
            FavoriteNotesScreen(viewModel, navController)
        }


        composable(
            route = "noteDetail/{title}/{content}",
            arguments = listOf(
                navArgument("title") { type = NavType.StringType },
                navArgument("content") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title") ?: ""
            val content = backStackEntry.arguments?.getString("content") ?: ""
            NoteDetailScreen(title = title, content = content)
        }
    }

}


