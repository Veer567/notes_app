package com.example.practice2.presentation.screen.addEditNote

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.example.practice2.R
import com.example.practice2.presentation.util.AppTopBar
import com.example.practice2.presentation.util.ConfirmationDialog
import com.example.practice2.presentation.util.IconBox
import com.example.practice2.presentation.util.SpacerComponent
import com.example.practice2.ui.theme.Alert_Green
import com.example.practice2.ui.theme.Background_Grey_Light
import com.example.practice2.ui.theme.Icon_Grey
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditNoteScreen(
    viewModel: AddEditNoteViewModel,
    noteId: Int?,
    mode: NoteScreenMode,
    onNavigateBack: () -> Unit,
    onNavigateToEdit: (Int) -> Unit
) {

    val title by viewModel.title.collectAsState()
    val content by viewModel.content.collectAsState()


    var showSaveDialog by remember { mutableStateOf(false) }
    var showDiscardDialog by remember { mutableStateOf(false) }
    var showEmptyDialog by remember { mutableStateOf(false) }

    fun handleBack() {
        if (viewModel.hasUnsavedChanges()) {
            showDiscardDialog = true
        } else {
            onNavigateBack()
        }
    }

    BackHandler { handleBack() }

    LaunchedEffect(Unit) {
        viewModel.navigateBack.collectLatest {
            onNavigateBack()
        }
    }

    Scaffold(
        containerColor = Background_Grey_Light,
        contentWindowInsets = WindowInsets.safeDrawing,

        topBar = {
            AppTopBar(
                title = when {
                    noteId == null -> stringResource(R.string.new_note)
                    mode == NoteScreenMode.VIEW -> stringResource(R.string.view_note)
                    else -> stringResource(R.string.edit_note)
                },
                showBack = true,
                onBackClick = { handleBack() }
            ) {
                when (mode) {
                    NoteScreenMode.VIEW -> {
                        IconBox(
                            painterResource(R.drawable.edit),
                            "Edit",
                            backgroundColor = Icon_Grey
                        ) {
                            handleBack()
                            onNavigateToEdit(noteId!!)
                        }
                    }

                    NoteScreenMode.EDIT -> {
                        IconBox(
                            painterResource(R.drawable.save),
                            "Save",
                            backgroundColor = Icon_Grey
                        ) {
                            if (title.isBlank() && content.isBlank()) {
                                showEmptyDialog = true
                            } else {
                                showSaveDialog = true
                            }
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Title",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge
            )

            NoteTextField(
                value = title,
                onValueChange = viewModel::onTitleChange,
                enabled = mode == NoteScreenMode.EDIT,
                placeholder = "Enter note title...",

                )

            Text(
                text = "Content",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge
            )

            NoteTextField(
                value = content,
                onValueChange = viewModel::onContentChange,
                enabled = mode == NoteScreenMode.EDIT,
                placeholder = "Enter note content...",
                singleLine = false,
                modifier = Modifier
                    .weight(.5f)
            )
            Spacer(
                modifier = Modifier
                    .weight(.5f)
            )


        }

    }

    if (showSaveDialog) {
        ConfirmationDialog(
            icon = painterResource(R.drawable.info_outline),
            message = stringResource(R.string.save_note),
            primaryButtonText = stringResource(R.string.discard),
            primaryButtonColor = Color.Red,
            onPrimaryClick = { showSaveDialog = false },
            secondaryButtonText = stringResource(R.string.save),
            secondaryButtonColor = Alert_Green,
            onSecondaryClick = {
                showSaveDialog = false
                viewModel.saveNote()
            },
            onDismiss = { showSaveDialog = false }
        )
    }

    if (showDiscardDialog) {
        ConfirmationDialog(
            icon = painterResource(R.drawable.info_outline),
            message = stringResource(R.string.discard_changes),
            primaryButtonText = stringResource(R.string.discard),
            primaryButtonColor = Color.Red,
            onPrimaryClick = {
                showDiscardDialog = false
                onNavigateBack()
            },
            secondaryButtonText = stringResource(R.string.keep),
            secondaryButtonColor = Alert_Green,
            onSecondaryClick = { showDiscardDialog = false },
            onDismiss = { showDiscardDialog = false }
        )
    }

    if (showEmptyDialog) {
        ConfirmationDialog(
            icon = painterResource(R.drawable.info_outline),
            message = stringResource(R.string.Title_Or_Content),
            primaryButtonText = stringResource(R.string.ok),
            primaryButtonColor = Color.Red,
            onPrimaryClick = { showEmptyDialog = false },
            onDismiss = { showEmptyDialog = false }
        )
    }
}

@Composable
fun NoteTextField(
    value: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean,
    placeholder: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true
) {
    val textStyle = MaterialTheme.typography.titleLarge

    TextField(
        value = value,
        onValueChange = onValueChange,
        enabled = enabled,
        modifier = modifier.fillMaxWidth(),
        textStyle = textStyle,
        placeholder = {
            Text(
                text = placeholder,
                color = Color.Gray,
                style = textStyle
            )
        },
        singleLine = singleLine,
        shape = RoundedCornerShape(12.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFF2A2F36),
            unfocusedContainerColor = Color(0xFF2A2F36),
            disabledContainerColor = Color(0xFF2A2F36),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            disabledTextColor = Color.White.copy(alpha = 0.7f),
            focusedPlaceholderColor = Color.Gray,
            unfocusedPlaceholderColor = Color.Gray
        )
    )
}

