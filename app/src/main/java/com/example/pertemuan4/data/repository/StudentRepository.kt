package com.example.pertemuan4.data.repository

import com.example.pertemuan4.data.model.Student
import com.example.pertemuan4.data.source.StudentLocalDataSource

interface StudentRepository {
    fun getStudents(): List<Student>
    fun getStudentById(id: Int): Student?
}

class DefaultStudentRepository(
    private val dataSource: StudentLocalDataSource
) : StudentRepository {
    override fun getStudents(): List<Student> {
        return dataSource.getStudents()
    }
    override fun getStudentById(id: Int): Student? {
        return dataSource.getStudentById(id)
    }
}