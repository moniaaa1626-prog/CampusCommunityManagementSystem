package com.campuscommunity.memberc
import com.campuscommunity.Student

class StudentRegistration {

    private val students = mutableListOf(
        Student(
            username = "aisha",
            password = "Student123",
            studentId = "S001",
            fullName = "Aisha Khan",
            email = "aisha.khan@student.ac.uk",
            course = "Computing"
        ),

        Student(
            username = "daniel",
            password = "Student123",
            studentId = "S002",
            fullName = "Daniel Green",
            email = "daniel.green@student.ac.uk",
            course = "Business Management"
        ),
        Student(
            username = "maya",
            password = "Student123",
            studentId = "S003",
            fullName = "Maya Patel",
            email = "maya.patel@student.ac.uk",
            course = "Cyber Security"
        ),
        Student(
            username = "omar",
            password = "Student123",
            studentId = "S004",
            fullName = "Omar Hassan",
            email = "omar.hassan@student.ac.uk",
            course = "Software Engineering"
        ),
        Student(
            username = "emily",
            password = "Student123",
            studentId = "S005",
            fullName = "Emily Carter",
            email = "emily.carter@student.ac.uk",
            course = "Psychology"
        ),
        Student(
            username = "lucas",
            password = "Student123",
            studentId = "S006",
            fullName = "Lucas Martin",
            email = "lucas.martin@student.ac.uk",
            course = "Digital Marketing"
        )
    )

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