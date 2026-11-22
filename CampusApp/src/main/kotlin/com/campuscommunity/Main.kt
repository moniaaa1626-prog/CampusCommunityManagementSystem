package com.campuscommunity

import com.campuscommunity.memberc.MemberCTest
import com.campuscommunity.memberc.StudentRegistration

fun main() {
    println("Welcome to Campus Community Management System!")

    val member = MemberCTest()
    member.introduce()
    val students = mutableListOf<Student>()
    val registration = StudentRegistration(students)
    val student1 = Student(
        username = "aisha",
        password = "Student123",
        studentId = "S001",
        fullName = "Aisha Khan",
        email = "aisha.khan@student.ac.uk",
        course = "Computing"
    )


    println("First registration: " + registration.registerStudent(student1))

    println("Duplicate registration: " + registration.registerStudent(student1))

    val newStudent = Student(
        username = "teststudent",
        password = "Student123",
        studentId = "S007",
        fullName = "Test Student",
        email = "test.student@example.com",
        course = "Computing"
    )

    println("New student registration: " +
            registration.registerStudent(newStudent))

    val duplicateEmailStudent = Student(
        username = "anotherstudent",
        password = "Student123",
        studentId = "S008",
        fullName = "Another Student",
        email = "aisha.khan@student.ac.uk",
        course = "Computing"
    )

    println("Duplicate email registration: " +
            registration.registerStudent(duplicateEmailStudent))

    val duplicateUsernameStudent = Student(
        username = "aisha",
        password = "Student123",
        studentId = "S009",
        fullName = "Username Test",
        email = "username.test@example.com",
        course = "Computing"
    )

    println("Duplicate username registration: " +
            registration.registerStudent(duplicateUsernameStudent))

}


