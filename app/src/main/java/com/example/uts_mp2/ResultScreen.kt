package com.example.uts_mp2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.uts_mp2.ui.theme.md_theme_light_background

@Composable
fun ResultScreen(nama: String, usia: String, jk: String, onBackToHome: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(md_theme_light_background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "HASIL DATA PENGGUNA",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Data Pengguna Berhasil Didaftar!", style = MaterialTheme.typography.titleMedium)
                Divider(Modifier.padding(vertical = 10.dp))
                ResultDetailRow(label = "Nama:", value = nama)
                ResultDetailRow(label = "Usia:", value = "$usia tahun")
                ResultDetailRow(label = "Jenis Kelamin:", value = jk)
            }
        }
        Spacer(modifier = Modifier.height(30.dp))

        OutlinedButton(onClick = onBackToHome) {
            Text("Kembali ke Home")
        }
    }
}

@Composable
fun ResultDetailRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(label, Modifier.weight(0.4f), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, Modifier.weight(0.6f), style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
    }
}