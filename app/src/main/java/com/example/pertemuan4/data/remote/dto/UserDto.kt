package com.example.pertemuan4.data.remote.dto

import com.example.pertemuan4.data.model.Student
import com.google.gson.annotations.SerializedName

data class UserDto(
    val id: Int,
    @SerializedName("firstName") val first_name: String,
    @SerializedName("lastName") val last_name: String,
    val email: String,
    val university: String
)

fun UserDto.toStudent() = Student(
    id = id,
    name = "$first_name $last_name",
    email = email,
    university = university
)
