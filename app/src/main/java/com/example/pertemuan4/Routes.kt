package com.example.pertemuan4

object Routes {
    const val HOME = "home"

    const val PROFILE = "profile"

    const val DETAIL = "detail/{studentId}"

    const val ABOUT = "about"

    fun detail(studentId: Int?): String = "detail/$studentId"
}