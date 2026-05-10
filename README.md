# TutorHub — Student-Tutor Session Booking System

## Description

TutorHub is a Java-based desktop application that connects students with tutors for academic sessions. The system allows students to register, search for available tutors, and book learning sessions. Tutors can register, log in to their dashboard, and manage their sessions. The application provides a graphical user interface (GUI) for all interactions, making it easy and accessible for both students and tutors.

---

## Group Members

| Full Name        | CMS ID        | Section   |
|------------------|---------------|-----------|
| Amaima           | 023-25-0522   | Section B |
| Maha Nazeer      | 023-25-0218   | Section B |
| Asma             | 023-25-0204   | Section B |
| Ifra Ishtiaque   | 023-25-0523   | Section B |

---

## Purpose

**Problem:** Students often struggle to find qualified tutors quickly, and tutors have no easy way to manage session bookings.

**Solution:** TutorHub provides a simple platform where students can register, search for tutors, and book sessions  while tutors can manage their availability and view bookings through a dedicated dashboard.

**Users:** University students seeking academic help, and tutors offering their services.

---

## Main Modules

| Module / Class       | Description                                                                 |
|----------------------|-----------------------------------------------------------------------------|
| `Main.java`          | Entry point of the application; launches the main GUI                       |
| `MainGUI.java`       | Main navigation window; directs users to student or tutor sections          |
| `StudentRegGUI.java` | GUI for student registration and profile creation                           |
| `StudentService.java`| Handles student-related business logic (registration, validation)           |
| `TutorRegGUI.java`   | GUI for tutor registration                                                  |
| `TutorLoginGUI.java` | GUI for tutor login and authentication                                      |
| `TutorDashboardGUI.java` | Tutor's main dashboard to manage sessions and view bookings             |
| `TutorService.java`  | Handles tutor-related business logic (login, data management)               |
| `SearchTutorGUI.java`| GUI for students to search and browse available tutors                      |
| `BookSessionGUI.java`| GUI for students to book a session with a selected tutor                    |
| `BookingService.java`| Handles booking logic, confirmation, and session management                 |
| `CheckStatusGUI.java`| GUI for students to check the status of their booked sessions               |
| `DBConnection.java`  | Manages database connectivity (MySQL)                                       |

---

## Key OOP Features

- **Encapsulation:** All entity fields are private with public getters/setters
- **Separation of Concerns:** GUI classes handle display; Service classes handle logic
- **Service Layer Pattern:** `StudentService`, `TutorService`, and `BookingService` separate business logic from the UI
- **Exception Handling:** Input validation and database errors are handled with try-catch blocks
- **GUI with Java Swing:** All screens are built using Java Swing components

---

## How to Run

### Requirements
- **JDK Version:** Java JDK 17 (or JDK 11+)
- **IDE:** IntelliJ IDEA / Eclipse / NetBeans
- **Database:** MySQL (if using database features)

### Steps to Compile and Run

**Option 1 — Using an IDE:**
1. Open the project folder in your IDE
2. Make sure the `src/` folder is set as the source root
3. Run `Main.java` as the main class

**Option 2 — Using Command Line:**
```bash
# Navigate to the project folder
cd your-project-folder

# Compile all Java files
javac -d out src/*.java

# Run the main class
java -cp out Main
```

### Database Setup (if applicable)
1. Open MySQL and create a database named `tutorhub`
2. Run any `.sql` scripts included in the project root
3. Update `DBConnection.java` with your MySQL username and password

---

## Demo Video

▶️ [Watch the Demo Video](https://drive.google.com/file/d/11FeGCJIGeeYX22DDPtnc18GozbQcUovv/view?usp=sharing) 
---

## GitHub Repository

🔗 [View on GitHub](https://github.com/asma-abro/TutorHub) 
---

*Submitted for Object-Oriented Programming Course — Section B, 2026*
