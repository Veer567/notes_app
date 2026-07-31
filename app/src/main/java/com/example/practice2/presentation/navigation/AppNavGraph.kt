package com.example.practice2.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.practice2.data.repositry.providePostRemoteRepository
import com.example.practice2.data.repositry.provideRepository
import com.example.practice2.data.repositry.provideUserRemoteRepository
import com.example.practice2.presentation.auth.AuthViewModelFactory
import com.example.practice2.presentation.screen.addEditNote.AddEditNoteScreen
import com.example.practice2.presentation.screen.addEditNote.AddEditNoteViewModel
import com.example.practice2.presentation.screen.addEditNote.AddEditNoteViewModelFactory
import com.example.practice2.presentation.screen.addEditNote.NoteScreenMode
import com.example.practice2.presentation.screen.auth.AuthScreen
import com.example.practice2.presentation.screen.auth.AuthViewModel
import com.example.practice2.presentation.screen.importposts.ImportPostsScreen
import com.example.practice2.presentation.screen.importposts.ImportPostsViewModel
import com.example.practice2.presentation.screen.importposts.ImportPostsViewModelFactory
import com.example.practice2.presentation.screen.noteList.NotesListScreen
import com.example.practice2.presentation.screen.noteList.NotesViewModel
import com.example.practice2.presentation.screen.noteList.NotesViewModelFactory
import com.example.practice2.presentation.screen.searchNote.SearchViewModel
import com.example.practice2.presentation.screen.searchNote.SearchViewModelFactory
import com.example.practice2.presentation.screen.searchNote.searchNote

@Composable
fun AppNavGraph(navController: NavHostController) {

    //this provides app context req for dependency creation
    val context = LocalContext.current

    // Creates repository once and shares it across all screens
    val repository = remember {
        provideRepository(context)
    }

    //Define navigation graph and screen destination
    NavHost(
        navController = navController,
        startDestination = Routes.AUTH
    ) {
        composable(Routes.AUTH) {

            val authViewModel: AuthViewModel = viewModel(
                factory = AuthViewModelFactory(
                    userRemoteRepository = provideUserRemoteRepository(context)
                )
            )

            AuthScreen(
                viewModel = authViewModel,
                onAuthSuccess = {
                    navController.navigate(Routes.NOTES_LIST) {
                        popUpTo(Routes.AUTH) {
                            inclusive = true
                        }
                    }
                }
            )
        }


        //Note list screen
        composable(Routes.NOTES_LIST) {
            val viewModel: NotesViewModel = viewModel(
                factory = NotesViewModelFactory(repository)
            )

            NotesListScreen(
                viewModel = viewModel,
                onAddClick = {
                    navController.navigate(
                        Routes.addEditNote(null, NoteScreenMode.EDIT)
                    )
                },
                onNoteClick = { id, mode ->
                    navController.navigate(
                        Routes.addEditNote(id, mode)
                    )
                },

                onSearchClick = {
                    navController.navigate(Routes.SEARCH)
                },
                onImportPostsClick = {
                    navController.navigate(Routes.IMPORT_POSTS)
                }
            )
        }

        composable(Routes.IMPORT_POSTS) {
            providePostRemoteRepository()
            val importPostsViewModel: ImportPostsViewModel = viewModel(
                factory = ImportPostsViewModelFactory(
                    postRemoteRepository = providePostRemoteRepository(),
                    noteRepository = repository
                )
            )
            ImportPostsScreen(
                viewModel = importPostsViewModel,
            )
        }


        //Add/Edit through Note_List Screen
        composable(
            route = Routes.ADD_EDIT_NOTE_ROUTE,
            arguments = listOf(
                navArgument("noteId") {
                    type = NavType.IntType
                    defaultValue = -1
                },
                navArgument("mode") {
                    type = NavType.StringType
                    defaultValue = "EDIT"
                }
            )
        ) { backStackEntry ->

            val noteId = backStackEntry.arguments
                ?.getInt("noteId")
                ?.takeIf { it != -1 }

            val mode = NoteScreenMode.valueOf(
                backStackEntry.arguments?.getString("mode") ?: "EDIT"
            )

            val viewModel: AddEditNoteViewModel = viewModel(
                factory = AddEditNoteViewModelFactory(
                    repository = repository,
                    noteId = noteId
                )
            )

            AddEditNoteScreen(
                viewModel = viewModel,
                noteId = noteId,
                mode = mode,
                onNavigateBack = {
                    navController.popBackStack(
                        route = Routes.NOTES_LIST,
                        inclusive = false
                    )
                },
                onNavigateToEdit = { id ->
                    navController.navigate(
                        Routes.addEditNote(id, NoteScreenMode.EDIT)
                    ) {
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
        //Search note screen
        composable(Routes.SEARCH) {
            val searchViewModel: SearchViewModel = viewModel(
                factory = SearchViewModelFactory(repository)
            )

            searchNote(
                viewModel = searchViewModel,
                navController = navController,
                onNoteClick = { id: Int ->
                    navController.navigate(
                        Routes.addEditNote(id, NoteScreenMode.VIEW)
                    )
                },
            )
        }

    }
}