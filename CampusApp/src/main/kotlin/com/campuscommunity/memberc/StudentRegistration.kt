package com.campuscommunity.memberc
import com.campuscommunity.membera.Student

class StudentRegistration(
    private val students: MutableList<Student>
){
    fun studentIdExists(studentId: String): Boolean {
        return students.any { it.studentId == studentId }
    }

    fun emailExists(email: String): Boolean {
        return students.any { it.email == email }
    }

    fun usernameExists(username: String): Boolean {
        return students.any { it.username == username }
    }

    fun registerStudent(student: Student): Boolean {
        if (
            student.studentId.isBlank() ||
            student.fullName.isBlank() ||
            student.email.isBlank() ||
            student.course.isBlank() ||
            student.username.isBlank() ||
            student.password.isBlank()
        ) {
            return false
        }
        if (!student.email.contains("@") ||
            !student.email.substringAfter("@").contains(".")) {
            return false
        }
        if (studentIdExists(student.studentId)) {
            return false
        }

        if (emailExists(student.email)) {
            return false
        }
        if (usernameExists(student.username)) {
            return false
        }
        students.add(student)
        return true
    }
}