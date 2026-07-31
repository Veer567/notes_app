package com.example.practice2.presentation.screen.importposts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.practice2.R
import com.example.practice2.presentation.util.AppTopBar
import com.example.practice2.presentation.util.IconBox
import com.example.practice2.presentation.util.SpacerComponent
import com.example.practice2.ui.theme.Background_Grey_Light
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import com.example.practice2.presentation.util.NoteItem
import com.example.practice2.ui.theme.Icon_Grey


@Composable
fun ImportPostsScreen(
    viewModel: ImportPostsViewModel,
) {
    val uiState by viewModel.uiState.collectAsState()
    val pullState = rememberPullToRefreshState()

    Scaffold(
        containerColor = Background_Grey_Light,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            AppTopBar(title = "Remote Notes") {
                IconBox(
                    painter = painterResource(R.drawable.delete_24px),
                    contentDescription = "delete",
                    backgroundColor = Icon_Grey,
                    onClick = { viewModel.clearImportedPosts() }
                )
            }
        }
    ) { paddingValues ->

        PullToRefreshBox(
            isRefreshing = uiState is ImportPostsUiState.Loading,
            onRefresh = { viewModel.refreshPosts() },
            state = pullState,
            modifier = Modifier.padding(paddingValues)
        ) {
            when (uiState) {

                ImportPostsUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                ImportPostsUiState.EmptyOffline -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        item {
                            Text(
                                "No internet connection",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                            SpacerComponent(8.dp)
                            Text(
                                "Pull down to refresh when you're online",
                                color = Color.White
                            )
                        }
                    }
                }

                is ImportPostsUiState.Loaded -> {
                    val notes = (uiState as ImportPostsUiState.Loaded).posts
                    LazyColumn {

                        items(notes) { note ->
//                            Column(Modifier.padding(16.dp)) {
//                                Text(
//                                    note.title,
//                                    style = MaterialTheme.typography.titleMedium,
//                                    color = Color.White
//                                )
//                                SpacerComponent(4.dp)
//                                Text(
//                                    note.content,
//                                    color = Color.White
//                                )
//                            }
//                            HorizontalDivider()
                            Column(
                                Modifier.padding(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                NoteItem(
                                    title = note.title,
                                    color = Color(note.color.toInt()),
                                    content = note.content,
                                    onClick = {}
                                )

                            }
                        }
                    }
                }

                is ImportPostsUiState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text((uiState as ImportPostsUiState.Error).message,
                            color = Color.White
                        )

                    }
                }
            }
        }
    }
}
