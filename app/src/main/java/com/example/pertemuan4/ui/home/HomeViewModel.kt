package com.example.pertemuan4.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pertemuan4.data.model.Student
import com.example.pertemuan4.data.repository.StudentRepository

class HomeViewModel(private val repository: StudentRepository) : ViewModel() {
    var uiState by mutableStateOf(HomeUiState())
        private set

    init { loadStudents() }

    fun updateSearchQuery(query: String) {
        uiState = uiState.copy(searchQuery = query)
    }

    fun loadStudents() = loadData("")

    fun searchStudents() = loadData(uiState.searchQuery.trim())

    fun retry() = loadData(uiState.searchQuery.trim())

    private fun loadData(query: String) {
        uiState = uiState.copy(isLoading = true, errorMessage = null)
        val callback: (Result<List<Student>>) -> Unit = ::handleResult
        if (query.isBlank()) {
            repository.getStudents(callback)
        } else {
            repository.searchStudents(query, callback)
        }
    }

    private fun handleResult(result: Result<List<Student>>) {
        result
            .onSuccess { data ->
                uiState = uiState.copy(
                    students = data,
                    isLoading = false,
                    errorMessage = null
                )
            }
            .onFailure { error ->
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = error.message ?: "Gagal mengambil data"
                )
            }
    }
}
