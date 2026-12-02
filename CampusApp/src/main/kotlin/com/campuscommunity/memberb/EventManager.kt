package com.campuscommunity.memberb

import com.campuscommunity.membera.CampusSystem
import com.campuscommunity.membera.Event

class EventManager(private val campusSystem: CampusSystem) {

    private val events = campusSystem.events
    private val reservations = campusSystem.reservations

    private val validStatuses = listOf(
        "Upcoming", "Completed", "Cancelled"
    )

    // Member B - Add a new campus event
    fun addEvent(event: Event): Boolean {

        if (event.eventId.isBlank() ||
            event.title.isBlank() ||
            event.category.isBlank() ||
            event.organiser.isBlank() ||
            event.date.isBlank() ||
            event.time.isBlank() ||
            event.location.isBlank()
        ) {
            println("Event details cannot be empty.")
            return false
        }

        if (events.any {
                it.eventId.equals(event.eventId, ignoreCase = true)
            }) {
            println("Event ID already exists.")
            return false
        }

        if (event.maxCapacity <= 0) {
            println("Maximum capacity must be greater than zero.")
            return false
        }

        val status = validStatuses.find {
            it.equals(event.status.trim(), ignoreCase = true)
        }

        if (status == null) {
            println("Invalid event status.")
            return false
        }

        event.status = status
        events.add(event)

        println("Event added successfully: ${event.title}")
        return true
    }

    // Member B - Filter campus events by status
    fun getEventsByFilter(filter: String): List<Event> {
        return when (filter.trim().lowercase()) {
            "all" -> events.toList()
            "upcoming" -> events.filter { it.status == "Upcoming" }
            "completed" -> events.filter { it.status == "Completed" }
            "cancelled" -> events.filter { it.status == "Cancelled" }
            else -> emptyList()
        }
    }


    // Member B - Display all or filtered campus events
    fun viewEvents(filter: String = "All") {

        val filteredEvents = getEventsByFilter(filter)

        if (filteredEvents.isEmpty()) {
            println("No campus events found for this filter.")
            return
        }

        println("===== Campus Events ($filter) =====")
        println("Total events: ${filteredEvents.size}")

        for (event in filteredEvents) {

            println("Event ID: ${event.eventId}")
            println("Title: ${event.title}")
            println("Category: ${event.category}")
            println("Date: ${event.date}")
            println("Time: ${event.time}")
            println("Location: ${event.location}")
            println("Organiser: ${event.organiser}")
            println("Capacity: ${event.maxCapacity}")

            val booked = reservations.count {
                it.event.eventId == event.eventId &&
                        (it.status == "Active" ||
                                it.status == "Completed")
            }

            val available = (event.maxCapacity - booked)
                .coerceAtLeast(0)

            println("Booked places: $booked")
            println("Available places: $available")

            if (event.status == "Upcoming" && available <= 0) {
                println("Status: Full")
            } else {
                println("Status: ${event.status}")
            }

            println("-------------------------")
        }
    }

    // Member B - Update an existing campus event
    fun updateEvent(
        eventId: String,
        newTitle: String,
        newLocation: String,
        newStatus: String,
        newCapacity: Int
    ): Boolean {

        val event = events.find {
            it.eventId.equals(eventId.trim(), ignoreCase = true)
        }

        if (event == null) {
            println("Event not found.")
            return false
        }

        if (newTitle.isBlank() || newLocation.isBlank()) {
            println("Title and location cannot be empty.")
            return false
        }

        val status = validStatuses.find {
            it.equals(newStatus.trim(), ignoreCase = true)
        }

        if (status == null) {
            println("Invalid status.")
            println("Use Upcoming, Completed or Cancelled.")
            return false
        }

        // Member B - Validate the new maximum capacity
        if (newCapacity <= 0) {
            println("Maximum capacity must be greater than zero.")
            return false
        }

        val booked = reservations.count {
            it.event.eventId == event.eventId &&
                    (it.status == "Active" ||
                            it.status == "Completed")
        }

        if (newCapacity < booked) {
            println("Cannot reduce capacity below $booked existing bookings.")
            return false
        }
        // Member B - Only upcoming events can be cancelled
        if (status == "Cancelled" && event.status != "Upcoming") {
            println("Only upcoming events can be cancelled.")
            return false
        }



        event.title = newTitle.trim()
        event.location = newLocation.trim()
        event.status = status
        event.maxCapacity = newCapacity




    // Update linked reservation statuses
    if (status == "Cancelled" || status == "Completed")
    {
        for (reservation in reservations) {
            if (reservation.event.eventId == event.eventId &&
                reservation.status == "Active"
            ) {

                reservation.status = if (status == "Cancelled") {
                    "Event Cancelled"
                } else {
                    "Completed"
                }
            }
        }
    }

    println("Event updated successfully: ${event.title}")
    return true
}

// Member B - Delete an existing campus event
fun deleteEvent(eventId: String): Boolean {

    val event = events.find {
        it.eventId.equals(eventId.trim(), ignoreCase = true)
    }

    if (event == null) {
        println("Event not found.")
        return false
    }

    if (reservations.any {
            it.event.eventId == event.eventId
        }) {
        println("Cannot delete an event with existing reservations.")
        return false
    }

    events.remove(event)

    println("Event deleted successfully: ${event.title}")
    return true
}

// Member B - Search campus events
fun searchEvent(keyword: String): List<Event> {

    if (keyword.isBlank()) {
        println("Please enter a valid search keyword.")
        return emptyList()
    }

    val search = keyword.trim()

    val results = events.filter {
        it.eventId.contains(search, ignoreCase = true) ||
                it.title.contains(search, ignoreCase = true) ||
                it.category.contains(search, ignoreCase = true) ||
                it.organiser.contains(search, ignoreCase = true) ||
                it.date.contains(search, ignoreCase = true) ||
                it.location.contains(search, ignoreCase = true)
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
