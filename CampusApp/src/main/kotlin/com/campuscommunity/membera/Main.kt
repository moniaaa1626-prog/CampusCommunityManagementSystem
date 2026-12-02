package com.campuscommunity.membera
import com.campuscommunity.memberc.StudentRegistration
import com.campuscommunity.memberc.Authentication
import com.campuscommunity.memberc.EventAnalytics
import com.campuscommunity.memberb.EventManager
import com.campuscommunity.memberb.eventManagementMenu

fun main() {

    val system = CampusSystem()
    val registration = StudentRegistration(system.students)
    val authentication = Authentication(system)
    val analytics = EventAnalytics(system)
    val eventManager = EventManager(system)
    var currentUser: User? = null

    while (true) {
        println()
        println("===== MAIN MENU =====")
        println("1. View and Search Events")
        println("2. Make Event Reservation")
        println("3. View and Cancel My Reservation")
        println("4. Register New Student")
        println("5. Login")
        println("6. Logout")
        println("7. Community Event Analytics")
        println("8. Event Management")
        println("0. Exit")

        println("Choose an option: ")
        val choice = readln()

        println("CAMPUS COMMUNITY MANAGEMENT SYSTEM")
        println("----------------------------------")

        when (choice) {

            "0" -> {
                println("Goodbye!")
                return
            }

            "1" -> {
                if (currentUser?.role == "Student") {
                    viewAndSearchEvents(system)
                } else {
                    println("Access denied. Student login required.")
                }
            }

            "2" -> {
                val student = currentUser as? Student

                if (student != null) {
                    makeEventReservation(system, student)
                } else {
                    println("Access denied. Student login required.")
                }
            }
            "3" -> {
                val student = currentUser as? Student

                if (student != null) {
                    viewAndCancelReservation(system, student)
                } else {
                    println("Access denied. Student login required.")
                }
            }

            "4" -> {
                println("===== STUDENT REGISTRATION =====")
                print("Enter Student ID: ")
                val studentId = readln()

                print("Enter Full Name: ")
                val fullName = readln()

                print("Enter Email: ")
                val email = readln()

                print("Enter Username: ")
                val username = readln()

                print("Enter Password: ")
                val password = readln()

                print("Enter Course: ")
                val course = readln()

                val newStudent = Student(
                    username = username,
                    password = password,
                    studentId = studentId,
                    fullName = fullName,
                    email = email,
                    course = course
                )
                val success = registration.registerStudent(newStudent)

                if (success) {
                    println("Student registered successfully!")
                } else {
                    println("Registration failed. Please check your details. All fields are required, the email must be valid, and the Student ID, email and username must be unique.")
                }


            }

            "5" -> {
                println("===== LOGIN =====")
                print("Enter Username: ")
                val username = readln()

                print("Enter Password: ")
                val password = readln()
                val user = authentication.login(username, password)

                if (user == null) {
                    println("Invalid username or password.")
                } else {
                    currentUser = user

                    println("Login successful!")
                    println("Welcome, ${user.username}!")
                    println("Your role: ${user.role}")
                }
            }
            "6" -> {
                currentUser = null
                println("Logged out successfully!")
            }
            "7" -> {
                if (currentUser?.role == "Administrator") {
                    println("===== COMMUNITY EVENT ANALYTICS =====")
                    println("Cancelled events: ${analytics.countCancelledEvents()}")
                    println("Reservations for cancelled events: ${analytics.countReservationsForCancelledEvents()}")
                    val mostPopular = analytics.findMostPopularEvent()

                    if (mostPopular != null) {
                        println("Most popular completed event: ${mostPopular.title}")
                        println("Reservations: ${analytics.countReservations(mostPopular)}")
                        println("Occupancy: ${"%.2f".format(analytics.calculateOccupancy(mostPopular))}%")
                    } else {
                        println("No completed events available.")
                    }
                    val leastPopular = analytics.findLeastPopularEvent()

                    if (leastPopular != null) {
                        println("Least popular completed event: ${leastPopular.title}")
                        println("Reservations: ${analytics.countReservations(leastPopular)}")
                        println("Occupancy: ${"%.2f".format(analytics.calculateOccupancy(leastPopular))}%")
                    } else {
                        println("No completed events available.")
                    }
                    val mostPopularUpcoming = analytics.findMostPopularUpcomingEvent()

                    if (mostPopularUpcoming != null) {
                        println("===== MOST POPULAR UPCOMING EVENT =====")
                        println("Event: ${mostPopularUpcoming.title}")
                        println("Reservations: ${analytics.countReservations(mostPopularUpcoming)}")
                        println("Available places: ${analytics.calculateAvailablePlaces(mostPopularUpcoming)}")
                        println("Occupancy: ${"%.2f".format(analytics.calculateOccupancy(mostPopularUpcoming))}%")
                    } else {
                        println("No upcoming events available.")
                    }
                } else {

                    println("Access denied. Administrator login required.")
                }

            }
                "8" -> {
                    if (currentUser?.role == "Administrator") {
                        eventManagementMenu(eventManager)
                    } else {
                        println("Access denied. Administrator login required.")
                 }
            }
        }
    }
    }

fun viewAndSearchEvents(system: CampusSystem) {


        for (event in system.events) {
            println("------------------------------")
            println("Event ID: " + event.eventId)
            println("Title: " + event.title)
            println("Category: " + event.category)
            println("Organiser: " + event.organiser)
            println("Date: " + event.date)
            println("Time: " + event.time)
            println("Location: " + event.location)
            println("Capacity: " + event.maxCapacity)

            val booked = system.reservations.count {
                it.event.eventId == event.eventId &&
                        (it.status == "Active" || it.status == "Completed")
            }
            val available = event.maxCapacity - booked

            println("Booked places: " + booked)
            println("Available places: " + available)


            if (event.status == "Upcoming" && available == 0) {
                println("Status: Full")
            } else {
                println("Status: " + event.status)
            }
        }



        println()
        println("Enter 0 to return to the main menu.")
        print("Search by title, category, organiser or date: ")
        val search = readln().trim()

        if (search == "0") {
            return

        }

        var found = false

        for (event in system.events) {
            if (
                event.eventId.equals(search, ignoreCase = true) ||
                event.title.contains(search, ignoreCase = true) ||
                event.category.contains(search, ignoreCase = true) ||
                event.organiser.contains(search, ignoreCase = true) ||
                event.date.contains(search, ignoreCase = true)
            ) {


                println("Found: " + event.eventId + " - " + event.title)
                found = true
            }
        }

        if (!found) {
            println("No matching events found.")

        }


        var selectedEvent: Event? = null

        while (selectedEvent == null) {
            println("Enter 0 to return to the main menu.")
            print("Enter event Id to view details: ")
            val selectedId = readln().trim()

            if (selectedId == "0") {
                return
            }

            selectedEvent = system.events.find {
                it.eventId.equals(selectedId, ignoreCase = true)
            }

            if (selectedEvent == null) {
                println("Event ID does not exist. Please try again.")

            }

        }
        if (selectedEvent != null) {

            val booked = system.reservations.count {
                it.event.eventId == selectedEvent.eventId &&
                        (it.status == "Active" || it.status == "Completed")
            }

            val available = selectedEvent.maxCapacity - booked


            println("Category: ${selectedEvent.category}")
            println("Organiser: ${selectedEvent.organiser}")
            println("Date: ${selectedEvent.date}")
            println("Time: ${selectedEvent.time}")
            println("Location: ${selectedEvent.location}")
            println("Maximum capacity: ${selectedEvent.maxCapacity}")
            println("Booked places: $booked")
            println("Available places: $available")

            if (selectedEvent.status == "Upcoming" && available == 0) {
                println("Status: Full")
            } else {
                println("Status: ${selectedEvent.status}")
            }
        } else {
            println("No matching events found.")
        }


    }



fun makeEventReservation(system: CampusSystem, student: Student) {

    println("====== MAKE EVENT RESERVATION ======")

    var selectedEvent: Event? = null
    while (selectedEvent == null) {
        print("Enter Event ID to reserve: ")
        val eventId = readln()

        selectedEvent = system.events.find{
            it.eventId.equals(eventId, ignoreCase = true)
        }

        if (selectedEvent == null) {
            println("Event Id does not exist. Please try again.")
        }
    }
    println("Selected event: ${selectedEvent.title}")

    val reservedPlaces = system.reservations.count {
        it.event.eventId == selectedEvent.eventId &&
                (it.status == "Active" || it.status == "Completed")
    }
    val remainingPlaces = selectedEvent.maxCapacity - reservedPlaces

    if (selectedEvent.status == "Completed") {
        println("This event has already been completed.")
        println("Reservations are not available.")
        return
    }

    if (selectedEvent.status == "Cancelled") {
        println("This event has been cancelled.")
        println("Reservations are not available.")
        return
    }

    if (remainingPlaces <= 0 || selectedEvent.status == "Full") {
        println("This event is fully booked.")
        println("No places are available.")
        return
    }

    if (selectedEvent.status != "Upcoming") {
        println("This event is not available for reservation.")
        return
    }

    println("Available places: $remainingPlaces")
    println("This event is available for reservation.")

    val selectedStudent = student

    println("Student found:  ${selectedStudent.fullName}")

    val alreadyReserved = system.reservations.any {
        it.student.studentId == selectedStudent.studentId &&
                it.event.eventId == selectedEvent.eventId &&
                it.status == "Active"
    }

    if (alreadyReserved) {
        println("You already have reservation for this event. ")
        return
    }


    println("You can make reservation for this event.")

    val reservationId = "R%03d".format(
        (system.reservations.mapNotNull {
            it.reservationId.removePrefix("R").toIntOrNull()
        }.maxOrNull() ?: 0) + 1
    )

    println("New reservation ID: $reservationId")

    val newReservation = Reservation(
        reservationId,
        selectedStudent,
        selectedEvent,
        "Active"

    )

    system.addReservation(newReservation)

    println("Reservation created successfully.")
    println("Reservation ID: $reservationId")

    println("*********************************")
    println("CAMPUS COMMUNITY")
    println("EVENT RESERVATION")
    println("Student: ${selectedStudent.fullName}")
    println("Student ID: ${selectedStudent.studentId}")
    println("Event: ${selectedEvent.title}")
    println("Category: ${selectedEvent.category}")
    println("Date: ${selectedEvent.date}")
    println("Time: ${selectedEvent.time}")
    println("Location: ${selectedEvent.location}")
    println("Reservation ID: $reservationId")
    println("**********************************")
}

fun viewAndCancelReservation(system: CampusSystem, student: Student) {
    println("===== MY RESERVATION =====")
    println("Student found: ${student.fullName}")

    val studentReservations = system.reservations.filter {
        it.student.studentId == student.studentId
    }
    if (studentReservations.isEmpty()) {
            println("You have no reservations.")
        } else {
            println("====== Your Reservations ======")

            for (reservation in studentReservations) {
                println("------------------------------")
                println("Reservation ID: ${reservation.reservationId}")
                println("Event: ${reservation.event.title}")
                println("Date: ${reservation.event.date}")
                println("Time: ${reservation.event.time}")
                println("Status: ${reservation.status}")


            }
            println()
            print("Enter Reservation ID to cancel (or 0 to go back): ")
            val cancelId = readln()

            if (cancelId == "0") {
                println("No reservation cancelled")
            } else {
                val reservationToCancel = studentReservations.find {
                    it.reservationId.equals(cancelId, ignoreCase = true)
                }

                if (reservationToCancel == null) {
                    println("Reservation ID not found for this student.")
                } else {
                    println("Reservation found: ${reservationToCancel.event.title}")
                    println("Current status: ${reservationToCancel.status}")

                    if (reservationToCancel.status != "Active" ||
                        reservationToCancel.event.status != "Upcoming"
                    ) {

                        println("This reservation cannot be cancelled")

                    } else {
                        print("Are you sure you want to cancel this reservation? (Y/N): ")
                        val confirm = readln()

                        if (confirm.equals("Y", ignoreCase = true)) {
                            reservationToCancel.cancel()
                            println("Reservation cancelled successfully.")
                        } else {
                            println("Cancellation not completed.")
                        }
                    }

                }


            }

        }
    }


