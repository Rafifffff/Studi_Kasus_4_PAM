package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.filkom.mycv2.screen.viewmodel.AuthViewModel

@Composable
fun Login(
    onLoginSuccess: (Map<String, String>) -> Unit,
    onDaftar: () -> Unit,
    authViewModel: AuthViewModel = viewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("LOGIN", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth().padding(8.dp))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth().padding(8.dp))

        if (error.isNotEmpty()) {
            Text(text = error, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = {
                authViewModel.login(email, password,
                    onSuccess = { user -> onLoginSuccess(user) },
                    onError = { msg -> error = msg }
                )
            },
            modifier = Modifier.padding(top = 16.dp).fillMaxWidth(0.5f)
        ) {
            Text("LOGIN")
        }

        Button(
            onClick = onDaftar,
            modifier = Modifier.padding(top = 8.dp).fillMaxWidth(0.5f)
        ) {
            Text("DAFTAR")
        }
    }
}
