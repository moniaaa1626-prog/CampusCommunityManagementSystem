package com.campuscommunity.memberc

import com.campuscommunity.Event
import com.campuscommunity.Reservation

class EventAnalytics(
    private val events: List<Event>,
    private val reservations: List<Reservation>
) {

    fun countReservations(event: Event): Int {
        return reservations.count {
            it.event.eventId == event.eventId &&
                    (it.status == "Active" || it.status == "Completed")
        }
    }

    fun calculateOccupancy(event: Event): Double {
        if (event.maxCapacity <= 0) {
            return 0.0
        }

        val booked = countReservations(event)

        return booked.toDouble() / event.maxCapacity * 100.0
    }

    fun calculateAvailablePlaces(event: Event): Int {
        val booked = countReservations(event)

        return (event.maxCapacity - booked).coerceAtLeast(0)
    }

    fun findMostPopularEvent(): Event? {
        val completedEvents = events.filter {
            it.status == "Completed"
        }

        return completedEvents.maxByOrNull {
            countReservations(it)
        }
    }

    fun findLeastPopularEvent(): Event? {
        val completedEvents = events.filter {
            it.status == "Completed"
        }

        return completedEvents.minByOrNull {
            countReservations(it)
        }
    }
    fun findMostPopularUpcomingEvent(): Event? {
        val upcomingEvents = events.filter {
            it.status == "Upcoming"
        }

        return upcomingEvents.maxByOrNull {
            countReservations(it)
        }
    }
    fun countCancelledEvents(): Int {
        return events.count {
            it.status == "Cancelled"
        }
    }
    fun countReservationsForCancelledEvents(): Int {
        return reservations.count {
            it.event.status == "Cancelled"
        }
    }

}