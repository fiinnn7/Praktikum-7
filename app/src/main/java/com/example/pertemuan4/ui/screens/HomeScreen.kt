package com.example.pertemuan4.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pertemuan4.ui.home.HomeUiState

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onOpenDetail: (Int?) -> Unit,
    onOpenProfile: () -> Unit,
    onOpenAbout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Daftar Mahasiswa", style = MaterialTheme.typography.headlineMedium)

        when {
            uiState.errorMessage != null -> {
                Text(uiState.errorMessage)
            }

            uiState.isLoading -> {
                Text("Memuat data mahasiswa...")
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.students, key = { it.id }) { student ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenDetail(student.id) }
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "ID: ${student.id}",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "Nama: ${student.name}",
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                Text(
                                    text = "${student.program} • Angkatan ${student.year}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                onOpenDetail(9999)
            }
        ) {
            Text("Uji Mahasiswa Tidak Ditemukan")
        }

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = onOpenProfile
        ) {
            Text("Buka Profile")
        }
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = onOpenAbout
        ) {
            Text("Buka About")
        }
    }
}