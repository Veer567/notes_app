package com.example.practice2.presentation.util

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.practice2.R
import com.example.practice2.ui.theme.Background_Grey_Light

@Composable
fun AboutDialog(
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Background_Grey_Light,
            modifier = Modifier.widthIn(min = 280.dp, max = 360.dp),
            tonalElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .widthIn(min = 280.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    stringResource(R.string.about),
                    color = Color.White,
//                        fontSize = 18.sp,
//                        fontWeight = FontWeight.SemiBold
                    style = MaterialTheme.typography.headlineSmall

                )

                HorizontalDivider(color = Color.DarkGray)

                Text(
                    text = stringResource(R.string.how_it_works),
                    color = Color.White,
//                        fontSize = 16.sp,
//                        fontWeight = FontWeight.Medium
                    style = MaterialTheme.typography.titleMedium
                )
                InfoBullet(stringResource(R.string.point_1))
                InfoBullet(stringResource(R.string.point_2))
                InfoBullet(stringResource(R.string.point_3))
                InfoBullet(stringResource(R.string.point_4))

                Text(
                    text = stringResource(R.string.your_data),
                    color = Color.White,
//                        fontSize = 16.sp,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = stringResource(R.string.info),
                    color = Color.LightGray,
                    style = MaterialTheme.typography.bodyMedium
                )


            }

        }
    }
}
