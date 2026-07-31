package com.example.practice2.presentation.screen.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice2.R
import com.example.practice2.presentation.util.IconBox

import com.example.practice2.presentation.util.SpacerComponent
import com.example.practice2.ui.theme.Background_Grey_Light
import com.example.practice2.ui.theme.Purple40
import com.example.practice2.ui.theme.cardColor
import com.example.practice2.ui.theme.containerColor


@Composable
fun AuthScreen(
    viewModel: AuthViewModel,
    onAuthSuccess: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    var isLoginMode by remember { mutableStateOf(true) }

    var name by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) {
            onAuthSuccess()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background_Grey_Light),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Purple40, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (isLoginMode) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = Color.White,
                    )
                }else{
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = Color.White,
                    )
                }
            }
            SpacerComponent(height = 16.dp)

            if (isLoginMode) {
                Text(
                    "Welcome Back",
                    color = Color.White,
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold
                )
            }else{
                Text(
                    "Getting Started",
                    color = Color.White,
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold
                )
            }

            SpacerComponent(height = 6.dp)

           if(isLoginMode) {
               Text(
                   "Access your notes and continue where you left off",
                   color = Color.White,
                   style = MaterialTheme.typography.titleSmall,
                   fontWeight = FontWeight.SemiBold
               )
           }else{
               Text(
                   "Create your account and start capturing your ideas instantly",
                   color = Color.White,
                   style = MaterialTheme.typography.titleSmall,
                   fontWeight = FontWeight.SemiBold
               )
           }

            SpacerComponent(height = 24.dp)


            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = androidx.compose.material3.CardDefaults.cardColors(
                    containerColor = cardColor
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    Text(
                        "Full Name",
                        color = Color.Gray,
                        style = MaterialTheme.typography.bodyLarge
                    )


                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        placeholder = { Text("John Doe") },
                        leadingIcon = {
                            Icon(Icons.Default.Person, null)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = containerColor,
                            focusedContainerColor = containerColor,
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = Purple40,
                            unfocusedTextColor = Color.White,
                            focusedTextColor = Color.White
                        ),
                        shape = RoundedCornerShape(14.dp)
                    )

                    if (!isLoginMode) {

                        Text(
                            "Username",
                            color = Color.Gray,
                            style = MaterialTheme.typography.bodyLarge
                        )

                        OutlinedTextField(
                            value = username,
                            onValueChange = { username = it },
                            placeholder = { Text("John") },
                            leadingIcon = {
                                Icon(Icons.Default.AlternateEmail, null)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedContainerColor = containerColor,
                                focusedContainerColor = containerColor,
                                unfocusedBorderColor = Color.Transparent,
                                focusedBorderColor = Purple40,
                                unfocusedTextColor = Color.White,
                                focusedTextColor = Color.White
                            ),
                            shape = RoundedCornerShape(14.dp)
                        )
                    }

                    Text("Email", color = Color.Gray, style = MaterialTheme.typography.bodyLarge)


                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("you@example") },
                        leadingIcon = {
                            Icon(Icons.Default.Mail, null)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = containerColor,
                            focusedContainerColor = containerColor,
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = Purple40,
                            unfocusedTextColor = Color.White,
                            focusedTextColor = Color.White
                        ),
                        shape = RoundedCornerShape(14.dp)
                    )

                    OutlinedButton(
                        modifier = Modifier.fillMaxWidth(),
                        enabled = uiState !is AuthUiState.Loading,
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Purple40,
                        ),
                        border = BorderStroke(1.dp, Color.Transparent),
                        onClick = {
                            viewModel.login(name, email)
                        }
                    ) {
                        if (uiState is AuthUiState.Loading) {
                            CircularProgressIndicator(
                                color = Purple40,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text(
                                "Sign In",
                                color = Color.White,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                    }

                    if (uiState is AuthUiState.Error) {

                        Text(
                            text = (uiState as AuthUiState.Error).message,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HorizontalDivider(modifier = Modifier.weight(1f))
                        Text("OR", color = Color.White)
                        HorizontalDivider(modifier = Modifier.weight(1f))

                    }

                    TextButton(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        onClick = {
                            isLoginMode = !isLoginMode
                        }
                    ) {
                        Text(
                            if (isLoginMode)
                                "Don't have an account? Register"
                            else
                                "Already have an account? Login",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                }
            }
        }
    }
}



