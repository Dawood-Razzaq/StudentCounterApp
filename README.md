# Student Counter Application (MAD Assignment 4)

## Objective
Design and develop an Android Student Counter application that stores multiple student records in Firebase Cloud Firestore. Each saved student must receive a sequential document ID (`Student-01`, `Student-02`, `Student-03`, and so on). The application also retrieves stored records and displays them to the user.

## Features
- **Student Input & Validation**: Input fields for Student Name and Section with required field validation (trims input, shows errors if empty, and prevents saving empty records).
- **Sequential Counter & Persistence**: Uses a Firestore transaction on `counters/students` (`lastNumber`) to generate sequential IDs (`Student-%02d`), ensuring reliability even when the app is closed or restarted without relying on in-memory static variables.
- **Save State Handling**: Disables the Save button while a save operation is running to prevent duplicate submissions.
- **Student List Screen**: Retrieves all saved students from Firestore ordered by their sequence number, displaying ID, Name, and Section with appropriate loading, empty, and failure messages.

## Tools & Technologies
- Programming Language: **Java**
- UI: **XML Layouts**, **ConstraintLayout**, **RecyclerView**
- Backend / Database: **Firebase Cloud Firestore**, **Firebase BoM**
- IDE: **Android Studio**

## Setup Steps
1. Clone or open the project in Android Studio (`https://github.com/Dawood-Razzaq/StudentCounterApp.git`).
2. Obtain your `google-services.json` file from your Firebase Console.
3. Place `google-services.json` inside the `app/` directory (`app/google-services.json`).
4. Sync project with Gradle files.
5. Run the app on an Android Emulator or physical device (requires Internet permission).

## Screenshots
### Screen 1: Input Validation & Save Student
![Screen 1](screenshots/img%201.jpeg)

### Screen 2: Student List (Sequential IDs)
![Screen 2](screenshots/img%202.jpeg)
