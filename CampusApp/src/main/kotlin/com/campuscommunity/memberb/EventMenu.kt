package com.campuscommunity.memberb

import com.campuscommunity.membera.Event

fun eventManagementMenu(manager: EventManager) {
    while (true) {
        println("\n===== EVENT MANAGEMENT =====")
        println("1. Add Event")
        println("2. View Events")
        println("3. Update Event")
        println("4. Delete Event")
        println("5. Search Events")
        println("0. Return to Main Menu")
        print("Choose an option: ")

        when (readln().trim()) {
            "1" -> {
                print("Event ID: ")
                val id = readln()
                print("Title: ")
                val title = readln()
                print("Category: ")
                val category = readln()
                print("Organiser: ")
                val organiser = readln()
                print("Date: ")
                val date = readln()
                print("Time: ")
                val time = readln()
                print("Location: ")
                val location = readln()
                print("Maximum capacity: ")
                val capacity = readln().toIntOrNull()

                if (capacity == null || capacity <= 0) {
                    println("Invalid capacity.")
                    continue
                }

                val event = Event(
                    id, title, category, organiser,
                    date, time, location, capacity,
                    "Upcoming"
                )

                manager.addEvent(event)
            }

            "2" -> {

                println("\n===== VIEW EVENTS =====")
                println("1. All Events")
                println("2. Upcoming Events")
                println("3. Completed Events")
                println("4. Cancelled Events")
                println("0. Return to Event Management")
                print("Choose an option: ")

                when (readln().trim()) {
                    "1" -> manager.viewEvents("All")
                    "2" -> manager.viewEvents("Upcoming")
                    "3" -> manager.viewEvents("Completed")
                    "4" -> manager.viewEvents("Cancelled")
                    "0" -> continue
                    else -> println("Invalid filter option.")
                }
            }


            "3" -> {

                print("Event ID: ")
                val id = readln()

                print("New title: ")
                val title = readln()

                print("New location: ")
                val location = readln()

                print("New status: ")
                val status = readln()

                print("New maximum capacity: ")
                val capacity = readln().trim().toIntOrNull()

                if (capacity == null || capacity <= 0) {
                    println("Invalid capacity.")
                    continue
                }

                manager.updateEvent(
                    id, title, location, status, capacity
                )

            }

            "4" -> {
                print("Event ID: ")
                val id = readln()
                print("Confirm deletion (Y/N): ")

                if (readln().trim().equals("Y", true)) {
                    manager.deleteEvent(id)
                }
            }

            "5" -> {
                print("Search keyword: ")
                val results = manager.searchEvent(readln())

                if (results.isEmpty()) {
                    println("No matching events found.")
                } else {
                    results.forEach {
                        println("${it.eventId} - ${it.title} - ${it.status}")
                    }
                }
            }

            "0" -> return

            else -> println("Invalid option.")
        }
    }
}

