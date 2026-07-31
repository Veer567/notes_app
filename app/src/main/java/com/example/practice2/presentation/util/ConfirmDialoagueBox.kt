package com.example.practice2.presentation.util

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.practice2.ui.theme.Confirm

@Composable
fun ConfirmationDialog(
    icon: Painter,
    message: String,
    primaryButtonText: String,
    primaryButtonColor: Color,
    onPrimaryClick: () -> Unit,
    secondaryButtonText: String? = null,
    secondaryButtonColor: Color? = null,
    onSecondaryClick: (() -> Unit)? = null,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {

        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Confirm,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .widthIn(min = 280.dp, max = 320.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Icon(
                    painter = icon,
                    contentDescription = null,
                    tint = Color.Gray,
                    modifier = Modifier.size(40.dp)
                )

                SpacerComponent(height = 16.dp)
                Text(
                    text = message,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleMedium
                )

                SpacerComponent(height = 24.dp)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Button(
                        onClick = onPrimaryClick,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = primaryButtonColor
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(primaryButtonText, color = Color.White)
                    }
                    if(
                        secondaryButtonText !=null&&
                        secondaryButtonColor !=null&&
                        onSecondaryClick != null
                        ) {
                        Button(
                            onClick = onSecondaryClick,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = secondaryButtonColor
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(secondaryButtonText, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
