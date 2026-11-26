package com.campuscommunity.memberc

import com.campuscommunity.Student
import com.campuscommunity.Administrator
import com.campuscommunity.User

class Authentication(
    private val students: MutableList<Student>,
    private val administrators: MutableList<Administrator> = mutableListOf()
) {
    fun login(username: String, password: String): User? {
        val student = students.find {
            it.username == username && it.password == password
        }

        if (student != null) {
            return student
        }

        return administrators.find {
            it.username == username && it.password == password
        }
    }
}