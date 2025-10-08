package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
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
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "DETAIL",
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 20.sp
        )

        Text(text = "NIM: $nim", fontSize = 14.sp, modifier = Modifier.padding(vertical = 8.dp))
        Text(text = "Nama: $nama", fontSize = 14.sp, modifier = Modifier.padding(vertical = 8.dp))
        Text(text = "Email: $email", fontSize = 14.sp, modifier = Modifier.padding(vertical = 8.dp))
        Text(text = "Alamat: ${if (alamat.isNotEmpty()) alamat else "-"}", fontSize = 14.sp, modifier = Modifier.padding(vertical = 8.dp))

        Button(
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 20.dp),
            onClick = { onDaftar() }
        ) {
            Text("DAFTAR")
        }
    }
}

@Preview
@Composable
fun DetailScreenPreview() {
    DetailScreen("215150700111001", "Budi", "budi@example.com", "Malang", {})
}
