package com.campuscommunity.memberc
import com.campuscommunity.membera.CampusSystem
import com.campuscommunity.membera.User
class Authentication(
    private val system: CampusSystem
) {
    fun login(username: String, password: String): User? {
        val student = system.students.find {
            it.username == username && it.password == password
        }

        if (student != null) {
            return student
        }
        val admin = system.administrators.find {
            it.username == username && it.password == password
        }

        if (admin != null) {
            return admin
        }
        return null
    }
}
