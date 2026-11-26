
# Campus Community Management System

## Member C - Standalone Demonstration

This project is a standalone demonstration of Member C's
contributions to the Campus Community Management System.

## Implemented Features

### Task 7 - Student Registration
- Register students.
- Check for duplicate student IDs.
- Validate unique usernames and email addresses.

### Task 8 - Authentication and Role Management
- Student and administrator login.
- Role-based access control.
- Logout functionality.
- Restrict event analytics to administrators.

### Task 9 - Community Event Analytics
- Count event reservations.
- Calculate event occupancy.
- Calculate available places.
- Identify the most and least popular completed events.
- Identify the most popular upcoming event.
- Count cancelled events.
- Count reservations associated with cancelled events.

## Technologies
- Kotlin
- Gradle
- IntelliJ IDEA

## How to Run

Open a terminal in the repository root and run:

```powershell
.\CampusApp\gradlew.bat -p CampusApp run --console=plain
```

## Demonstration Login

Administrator:
- Username: admin
- Password: Admin123

Student:
- Select option 1 to run the registration demonstration.
- Select option 2 to log in.
- Username: aisha
- Password: Student123

These are demonstration credentials only.

## Menu

1. Student Registration
2. Authentication and Role Management
3. Community Event Analytics
4. Logout
0. Exit

## Notes

The application uses sample data for demonstration purposes.
This standalone version was prepared separately from the
group integration branch.
