package com.example.practice2.presentation.screen.searchNote

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.practice2.R
import com.example.practice2.presentation.util.EmptyState
import com.example.practice2.presentation.util.Search
import com.example.practice2.presentation.util.SearchResultList
import com.example.practice2.ui.theme.Background_Grey_Light


@Composable
fun searchNote(
    viewModel: SearchViewModel,
    onNoteClick: (Int) -> Unit
) {
    val query by viewModel.query.collectAsState()
    val results by viewModel.results.collectAsState()
    Scaffold(
        containerColor = Background_Grey_Light,
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
            ) {
            Search(
                value = query,
                onValueChange = viewModel::onQueryChange,
                onClear = viewModel::clearQuery
            )
            when {
                query.isBlank() -> {
                    EmptyState(
                        image = painterResource(R.drawable.bug_fixing_cuate),
                       stringResource(R.string.search_your_notes),
                        modifier = Modifier,
                    )
                }

                results.isEmpty() -> {
                    EmptyState(
                        image = painterResource(R.drawable.file_searching_cuate),
                        stringResource(R.string.file_not_found),
                        modifier = Modifier,

                    )
                }

                else -> SearchResultList(
                    notes = results,
                    onNoteClick
                )
            }
        }
    }
}