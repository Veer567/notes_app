package com.example.practice2.presentation.util

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun SpacerComponent(
    width: Dp = 0.dp,
    height: Dp = 0.dp
) {
    Spacer(
        modifier = Modifier
            .then(if (width > 0.dp) Modifier.width(width) else Modifier)
            .then(if (height > 0.dp) Modifier.height(height) else Modifier)
    )
}