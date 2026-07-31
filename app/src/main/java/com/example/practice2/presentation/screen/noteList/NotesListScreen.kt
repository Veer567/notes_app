package com.example.practice2.presentation.screen.noteList

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.practice2.R
import com.example.practice2.data.local.entity.NoteEntity
import com.example.practice2.presentation.screen.addEditNote.NoteScreenMode
import com.example.practice2.presentation.util.AboutDialog
import com.example.practice2.presentation.util.AppTopBar
import com.example.practice2.presentation.util.ConfirmationDialog
import com.example.practice2.presentation.util.EmptyState
import com.example.practice2.presentation.util.IconBox
import com.example.practice2.presentation.util.NoteItem
import com.example.practice2.presentation.util.SwipeToDeleteNote
import com.example.practice2.ui.theme.Background_Grey_Light
import com.example.practice2.ui.theme.Icon_Grey

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesListScreen(
    viewModel: NotesViewModel,
    onAddClick: () -> Unit,
    onNoteClick: (Int, NoteScreenMode) -> Unit,
    onSearchClick: () -> Unit,
    onImportPostsClick: () -> Unit
) {
    val notes by viewModel.notes.collectAsState()
    var showInfoDialog by remember { mutableStateOf(false) }
    var noteToDelete by remember { mutableStateOf<NoteEntity?>(null) }
    Scaffold(
        containerColor = Background_Grey_Light,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            AppTopBar(title = stringResource(R.string.Note_Title)) {
                IconBox(
                    painter = painterResource(R.drawable.search),
                    contentDescription = "Search",
                    onClick = onSearchClick,
                    backgroundColor = Icon_Grey
                )
                IconBox(
                    painter = painterResource(R.drawable.docs_24px),
                    contentDescription = "api",
                    onClick = onImportPostsClick,
                    backgroundColor = Icon_Grey
                )

                IconBox(
                    painter = painterResource(R.drawable.info_outline),
                    contentDescription = "Info",
                    onClick = { showInfoDialog = true },
                    backgroundColor = Icon_Grey
                )

            }
        },
        floatingActionButton = {
            IconBox(
                painter = painterResource(R.drawable.add),
                contentDescription = "Add",
                shape = CircleShape,
                onClick = onAddClick,
                enableDropShadow = true,
                size = 56.dp,
                modifier = Modifier.padding(end = 16.dp , bottom = 16.dp)
            )
        }
    ) { paddingValues ->
        if (notes.isEmpty()) {
            EmptyState(
                image = painterResource(R.drawable.empty_rafiki),
                text = stringResource(R.string.empty_note_list),
                modifier = Modifier.padding(paddingValues)
            )

        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(
                    items = notes,
                    key = { it.id }
                ) { note ->

                    SwipeToDeleteNote(
                        onSwipe = { noteToDelete = note }
                    ) {
                        NoteItem(
                            title = note.title,
                            color = Color(note.color.toInt()),
                            onClick = {
                                onNoteClick(note.id, NoteScreenMode.VIEW)
                            }
                        )
                    }
                }
            }
        }
    }

    if (noteToDelete != null) {
        ConfirmationDialog(
            icon = painterResource(R.drawable.info_outline),
            message = stringResource(R.string.delete),
            primaryButtonText = stringResource(R.string.discard),
            primaryButtonColor = Color.Red,
            onPrimaryClick = {
                viewModel.deleteNote(noteToDelete!!)
                noteToDelete = null
            },
            secondaryButtonText = "Cancel",
            secondaryButtonColor = Icon_Grey,
            onSecondaryClick = { noteToDelete = null },
            onDismiss = { noteToDelete = null }
        )
    }

    if (showInfoDialog) {
        AboutDialog(onDismiss = { showInfoDialog = false })
    }
}


