package com.example.practice2.presentation.util

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice2.R
import com.example.practice2.ui.theme.Icon_Grey
import com.example.practice2.ui.theme.White10

@Composable
fun Search(
    value: String,
    onValueChange: (String) -> Unit,
    onClear: () -> Unit
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(
            stringResource(R.string.search_hint),
            fontSize = 16.sp)},
        singleLine = true,
        textStyle = LocalTextStyle.current.copy(
            fontSize = 20.sp,
            color = Color.White
        ),
        trailingIcon = {
            if (value.isNotEmpty()) {
                IconBox(
                    painter = painterResource(R.drawable.close),
                    contentDescription = "Clear",
                    onClick = onClear,
                    backgroundColor = Color.Transparent
                )
            }
        },
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Icon_Grey,
            focusedContainerColor = Icon_Grey,
            unfocusedPlaceholderColor = White10,
            focusedPlaceholderColor = White10,
            focusedTrailingIconColor = Color.White,
            unfocusedTrailingIconColor = Color.White,
            focusedTextColor =White10 ,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}
