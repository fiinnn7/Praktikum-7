package com.example.pertemuan4.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pertemuan4.ui.detail.DetailUiState

@Composable
fun DetailScreen(
    studentId: Int,
    onBack: () -> Unit,
    onOpenProfile: () -> Unit,
    uiState: DetailUiState
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Detail Mahasiswa", style = MaterialTheme.typography.headlineMedium)

        when {
            uiState.errorMsg != null -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Mahasiswa Tidak Ditemukan",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Text(
                            text = uiState.errorMsg,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Text(
                            text = "Periksa kembali ID mahasiswa atau kembali ke daftar mahasiswa.",
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Button(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = onBack
                        ) {
                            Text("Kembali ke Home")
                        }
                    }
                }
            }

            uiState.student != null -> {
                val student = uiState.student
                Text("ID: ${student.id}")
                Text("Nama: ${student.name}")
                Text("Program: ${student.program}")
                Text("Angkatan: ${student.year}")

                Button(onClick = onOpenProfile) {
                    Text("Buka Profile")
                }
                Button(onClick = onBack) {
                    Text("Kembali")
                }
            }
        }
    }
}
