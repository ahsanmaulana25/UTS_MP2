package com.example.uts_mp2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.uts_mp2.ui.theme.md_theme_light_background
import com.example.uts_mp2.ui.theme.md_theme_light_error
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(
    onNavigateToResult: (nama: String, usia: String, jk: String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val sharedPrefManager = remember { SharedPrefManager(context) }

    var nama by remember { mutableStateOf("") }
    var usia by remember { mutableStateOf("") }
    val radioOptions = listOf("Laki-laki", "Perempuan")
    var jenisKelamin by remember { mutableStateOf(radioOptions.first()) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        nama = sharedPrefManager.getNama() ?: ""
        usia = sharedPrefManager.getUsia() ?: ""
        jenisKelamin = sharedPrefManager.getJenisKelamin() ?: radioOptions.first()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(md_theme_light_background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Input Data Pengguna", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Lengkap") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = usia,
            onValueChange = { usia = it },
            label = { Text("Usia (1-100)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth().selectableGroup(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Jenis Kelamin:", style = MaterialTheme.typography.bodyLarge)
            radioOptions.forEach { text ->
                Row(
                    Modifier
                        .selectable(
                            selected = (text == jenisKelamin),
                            onClick = { jenisKelamin = text },
                            role = Role.RadioButton
                        )
                        .padding(start = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = (text == jenisKelamin),
                        onClick = null
                    )
                    Text(text = text, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        Spacer(modifier = Modifier.height(30.dp))

        if (errorMessage != null) {
            Text(errorMessage!!, color = md_theme_light_error, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(10.dp))
        }

        Button(
            onClick = {
                if (validateInput(nama, usia, jenisKelamin, radioOptions, onError = { errorMessage = it })) {
                    scope.launch {
                        sharedPrefManager.saveData(nama, usia, jenisKelamin)
                        onNavigateToResult(nama, usia, jenisKelamin)
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Kirim Data", style = MaterialTheme.typography.titleMedium)
        }
    }
}

fun validateInput(nama: String, usiaStr: String, jenisKelamin: String, options: List<String>, onError: (String) -> Unit): Boolean {
    val usiaNum = usiaStr.toIntOrNull()

    if (nama.isBlank() || usiaStr.isBlank()) {
        onError("Semua kolom wajib diisi.")
        return false
    }
    if (usiaNum == null || usiaNum !in 1..100) {
        onError("Usia harus berupa angka antara 1 sampai 100.")
        return false
    }
    if (jenisKelamin !in options) {
        onError("Jenis kelamin wajib dipilih.")
        return false
    }
    onError(null.toString())
    return true
}