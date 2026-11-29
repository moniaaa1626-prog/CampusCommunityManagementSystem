package com.campuscommunity.membera

class CampusSystem {
    val students = mutableListOf<Student>()
    val administrators = mutableListOf<Administrator>()
    val events = mutableListOf<Event>()
    val reservations = mutableListOf<Reservation>()

    init {

        administrators.add(
            Administrator("admin", "Admin123")
        )
        students.add(
            Student("aisha", "Student123", "S001", "Aisha Khan", "aisha.khan@student.ac.uk",
                "Computing")
        )
        students.add(
            Student("daniel", "Student123", "S002", "Daniel Green", "daniel.green@student.ac.uk",
                "Business Management")
        )
        students.add(
            Student("maya", "Student123", "S003","Maya Patel", "maya.patel@student.ac.uk",
                "Cyber Security")
        )
        students.add(
            Student("omar", "Student123", "S004", "Omar Hassan", "omar.hassan@student.ac.uk",
                "Software Engineering")
        )
        students.add(
            Student("emily", "Student123", "S005", "Emily Carter", "emily.carter@student.ac.uk",
                "Psychology")
        )
        students.add(
            Student("lucas","Student123","S006", "Lucas Martin", "lucas.martin@student.ac.uk",
                "Digital Marketing")
        )

        events.add(
            Event("E001", "Python Coding Workshop", "Academic", "Helen Moore", "14 Oct 2026", "14:00",
                "Computing Lab B12", 6,
                "Upcoming")
        )

        events.add(
            Event("E002", "Five-a-Side Football", "Sports", "Alex Turner", "16 Oct 2026", "17:00",
                "Sports Hall", 4, "Upcoming")
        )

        events.add(
            Event("E003", "Careers in Technology", "Careers", "Rachel Adams", "20 Oct 2026", "13:00",
                "Lecture Hall 2", 6, "Upcoming")
        )
        events.add(
            Event("E004", "Student Wellbeing Workshop", "Wellbeing", "Sarah Lewis", "05 Oct 2026", "11:00",
                "Room C05", 5, "Completed")
        )
        events.add(
            Event("E005", "Community Volunteering Day", "Volunteering", "James Wilson", "02 Oct 2026", "09:00",
                "Community Hub", 6, "Completed")
        )
        events.add(
            Event("E006", "International Students Social", "Social", "Maria Costa", "18 Oct 2026", "18:00",
                "Student Union", 5, "Cancelled")
        )
        reservations.add(
            Reservation("R001", students[0], events[0], "Active")
        )
        reservations.add(
            Reservation("R002", students[1], events[0], "Active")
        )
        reservations.add(
            Reservation("R003", students[2], events[0], "User Cancelled")
        )
        reservations.add(
            Reservation("R004", students[0], events[1], "Active")
        )
        reservations.add(
            Reservation("R005", students[1], events[1], "Active")
        )
        reservations.add(
            Reservation("R006", students[3], events[1], "Active")
        )
        reservations.add(
            Reservation("R007", students[4], events[1], "Active")
        )
        reservations.add(
            Reservation("R008", students[5], events[2], "Active")
        )
        reservations.add(
            Reservation("R009", students[0], events[3], "Completed")
        )
        reservations.add(
            Reservation("R010", students[2], events[3], "Completed")
        )
        reservations.add(
            Reservation("R011", students[3], events[4], "Completed")
        )
        reservations.add(
            Reservation("R012", students[4], events[4], "User Cancelled")
        )
        reservations.add(
            Reservation("R013", students[1], events[5], "Event Cancelled")
        )
        reservations.add(
        Reservation("R014", students[5], events[5], "Event Cancelled")
        )
    }
    fun addReservation(reservation: Reservation) {
        reservations.add(reservation)
    }
    // Member B - Add a new campus event
    fun addEvent(event: Event): Boolean {
        if (events.any { it.eventId == event.eventId }) {
            println("Event ID already exists.")
            return false
        }

        events.add(event)
        println("Event added successfully: ${event.title}")
        return true
    }

    // Member B - Display all campus events
    fun viewEvents() {
        if (events.isEmpty()) {
            println("No campus events available.")
            return
        }

        println("===== Campus Events =====")

        for (event in events) {
            println("Event ID: ${event.eventId}")
            println("Title: ${event.title}")
            println("Category: ${event.category}")
            println("Date: ${event.date}")
            println("Time: ${event.time}")
            println("Location: ${event.location}")
            println("Status: ${event.status}")
            println("-------------------------")
        }
    }

// Member B - Update an existing campus event


    fun updateEvent(
        eventId: String,
        newTitle: String,
        newLocation: String,
        newStatus: String
    ): Boolean {

        val event = events.find { it.eventId == eventId }

        if (event == null) {
            println("Event not found.")
            return false
        }

        event.title = newTitle
        event.location = newLocation
        event.status = newStatus

        println("Event updated successfully: ${event.title}")
        return true
    }


    // Member B - Delete an existing campus event
    fun deleteEvent(eventId: String): Boolean {

        val event = events.find { it.eventId == eventId }

        if (event == null) {
            println("Event not found.")
            return false
        }

        events.remove(event)

        println("Event deleted successfully: ${event.title}")
        return true
    }

    // Member B - Search campus events by ID or title
    fun searchEvent(keyword: String): List<Event> {

        val results = events.filter {
            it.eventId.contains(keyword, ignoreCase = true) ||
                    it.title.contains(keyword, ignoreCase = true)
        }

        if (results.isEmpty()) {
            println("No matching events found.")
        } else {
            println("===== Search Results =====")

            for (event in results) {
                println("Event ID: ${event.eventId}")
                println("Title: ${event.title}")
                println("Category: ${event.category}")
                println("Date: ${event.date}")
                println("Time: ${event.time}")
                println("Location: ${event.location}")
                println("Status: ${event.status}")
                println("-------------------------")
            }
        }

        return results
    }
}




