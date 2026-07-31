package com.example.practice2.presentation.util

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice2.R
import com.example.practice2.ui.theme.Background_Grey_Light
import com.example.practice2.ui.theme.Icon_Grey

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    showBack: Boolean = false,
    onBackClick: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    val ActionSpacing = 12.dp
    Column {

        TopAppBar(
            windowInsets = TopAppBarDefaults.windowInsets,
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Background_Grey_Light
            ),
            navigationIcon = {
                if (showBack && onBackClick != null) {
                    Row(
                        modifier = Modifier.padding(start = ActionSpacing),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconBox(
                            painter = painterResource(R.drawable.arrowback),
                            contentDescription = "Back",
                            size = 36.dp,
                            onClick = onBackClick,
                            backgroundColor = Icon_Grey
                        )
                    }
                }
            },
            title = {
                Text(
                    modifier = Modifier.padding(start = if (showBack) 8.dp else 0.dp),
                    text = title,
                    color = Color.White,
                    style = MaterialTheme.typography.displaySmall.takeIf { !showBack } ?: MaterialTheme.typography.titleLarge,

                )
            },
            actions = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(ActionSpacing),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(end = ActionSpacing),
                    content = actions
                )
            }
        )
    }
}