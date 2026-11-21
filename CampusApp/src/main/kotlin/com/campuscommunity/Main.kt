package com.campuscommunity

import com.campuscommunity.memberc.MemberCTest
import com.campuscommunity.memberc.Student
import com.campuscommunity.memberc.StudentRegistration

fun main() {
    println("Welcome to Campus Community Management System!")

    val member = MemberCTest()
    member.introduce()
    val registration = StudentRegistration()
    val student1 = Student(
        "S001",
        "Anna Smith",
        "anna@example.com",
        "Computer Science",
        "anna01",
        "Student123")
    println("First registration: " + registration.registerStudent(student1))

    println("Duplicate registration: " + registration.registerStudent(student1))

}


