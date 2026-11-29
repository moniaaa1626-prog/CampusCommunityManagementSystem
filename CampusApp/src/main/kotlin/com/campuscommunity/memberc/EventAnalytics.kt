package com.campuscommunity.memberc

import com.campuscommunity.membera.CampusSystem
import com.campuscommunity.membera.Event

class EventAnalytics(private val system: CampusSystem) {

    fun countReservations(event: Event): Int {
        return system.reservations.count {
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
        val events = system.events.filter {
            it.status == "Completed"
        }

        return events.maxByOrNull {
            countReservations(it)
        }
    }
    fun findLeastPopularEvent(): Event? {
        val events = system.events.filter {
            it.status == "Completed"
        }

        return events.minByOrNull {
            countReservations(it)
        }
    }
    fun findMostPopularUpcomingEvent(): Event? {
        val upcomingEvents = system.events.filter {
            it.status == "Upcoming"
        }

        return upcomingEvents.maxByOrNull {
            countReservations(it)
        }
    }
    fun countCancelledEvents(): Int {
        return system.events.count {
            it.status == "Cancelled"
        }
    }
    fun countReservationsForCancelledEvents(): Int {
        return system.reservations.count {
            it.event.status == "Cancelled"
        }
    }
}