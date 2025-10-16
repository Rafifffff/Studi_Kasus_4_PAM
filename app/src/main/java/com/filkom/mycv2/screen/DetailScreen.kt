package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DetailScreen(
    nim: String,
    nama: String,
    email: String,
    alamat: String,
    onDaftar: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("DETAIL", style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(16.dp))
        Text("NIM: $nim", fontSize = 16.sp)
        Text("Nama: $nama", fontSize = 16.sp)
        Text("Email: $email", fontSize = 16.sp)
        Text("Alamat: $alamat", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onDaftar, modifier = Modifier.fillMaxWidth(0.5f)) {
            Text("DAFTAR")
        }
    }
}
