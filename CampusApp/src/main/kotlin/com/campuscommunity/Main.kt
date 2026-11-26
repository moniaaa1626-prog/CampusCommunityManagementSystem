package com.campuscommunity

import com.campuscommunity.memberc.MemberCTest
import com.campuscommunity.memberc.StudentRegistration
import com.campuscommunity.memberc.Authentication
import com.campuscommunity.Administrator
import com.campuscommunity.memberc.EventAnalytics


fun demonstrateRegistration(registration: StudentRegistration) {
    println("Welcome to Campus Community Management System!")

    val member = MemberCTest()
    member.introduce()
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
    fun main() {

        val events = mutableListOf(
            Event("E001", "Python Coding Workshop", 6, "Upcoming"),
            Event("E002", "Football Tournament", 4, "Upcoming"),
            Event("E003", "Wellbeing Workshop", 6, "Completed"),
            Event("E004", "Volunteering Day", 6, "Completed"),
            Event("E005", "International Student Social", 5, "Cancelled")
        )

        val testStudent = Student(
            "teststudent",
            "Student123",
            "S100",
            "Test Student",
            "test@example.com",
            "Computing"
        )

        val reservations = mutableListOf(
            Reservation("R001", testStudent, events[0], "Active"),
            Reservation("R002", testStudent, events[0], "Active"),
            Reservation("R003", testStudent, events[0], "User Cancelled"),

            Reservation("R004", testStudent, events[1], "Active"),
            Reservation("R005", testStudent, events[1], "Active"),
            Reservation("R006", testStudent, events[1], "Active"),

            Reservation("R007", testStudent, events[2], "Completed"),
            Reservation("R008", testStudent, events[2], "Completed"),

            Reservation("R009", testStudent, events[3], "Completed"),

            Reservation("R010", testStudent, events[4], "Event Cancelled"),
            Reservation("R011", testStudent, events[4], "Event Cancelled")
        )

        val analytics = EventAnalytics(events, reservations)

        val students = mutableListOf<Student>()

        val administrators = mutableListOf(
            Administrator("admin", "Admin123")
        )

        val registration = StudentRegistration(students)
        val authentication = Authentication(students, administrators)
        var currentUser: User? = null
        while (true) {
            println("Welcome to Campus Community Management System!")
            println("===== MEMBER C MENU =====")
            println("1. Student Registration")
            println("2. Authentication and Role Management")
            println("3. Community Event Analytics")
            println("4. Logout")
            println("0. Exit")
            print("Choose an option: ")
            val choice = readln()

            when (choice) {
                "1" -> demonstrateRegistration(registration)
                "2" -> {
                    print("Enter username: ")
                    val username = readln()

                    print("Enter password: ")
                    val password = readln()

                    val student = authentication.login(username, password)

                    if (student != null) {
                        currentUser = student
                        println("Login successful!")
                        println("Welcome, ${student.username}!")
                        println("Role: ${student.role}")
                    } else {
                        println("Invalid username or password.")
                    }
                }


                "3" -> {
                    if (currentUser?.role == "Administrator") {
                        println("===== COMMUNITY EVENT ANALYTICS =====")

                        for (event in events) {
                            println("Event: ${event.title}")
                            println("Reservations: ${analytics.countReservations(event)}")
                            println("Occupancy: ${analytics.calculateOccupancy(event)}%")
                            println("Available places: ${analytics.calculateAvailablePlaces(event)}")
                            println("-------------------------")
                        }

                        println("Most popular completed event: ${analytics.findMostPopularEvent()?.title ?: "None"}")
                        println("Least popular completed event: ${analytics.findLeastPopularEvent()?.title ?: "None"}")
                        println("Most popular upcoming event: ${analytics.findMostPopularUpcomingEvent()?.title ?: "None"}")
                        println("Cancelled events: ${analytics.countCancelledEvents()}")
                        println("Reservations for cancelled events: ${analytics.countReservationsForCancelledEvents()}")

                    } else {
                        println("Access denied. Administrator login required.")
                    }
                }

                "4" -> {
                    currentUser = null
                    println("Logged out successfully!")
                }
                "0" -> {
                    println("Goodbye!")
                    return
                }
                else -> println("Invalid option.")
            }
        }
    }


