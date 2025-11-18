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
fun HomeScreen(onNavigateToForm: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(md_theme_light_background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Aplikasi Data Pengguna Sederhana",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(50.dp))

        Button(
            onClick = onNavigateToForm,
            modifier = Modifier
                .width(200.dp)
                .height(56.dp)
        ) {
            Text(text = "Mulai", style = MaterialTheme.typography.titleLarge)
        }
    }
}