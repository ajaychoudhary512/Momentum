🏆 Sports Club Management App (Android)

A Sports Club Management Android Application developed using Java in Android Studio.
The app helps sports clubs manage members, sports facilities, and events directly on the mobile device using local storage (SQLite / Room Database) without requiring a backend server.

This project demonstrates Android UI design, RecyclerView implementation, local database management, and structured application architecture.

---

📱 Features

👤 Member Management

- Add new club members
- View member details
- Update member information
- Delete members

🏟 Facility Management

- Add sports facilities (Ground, Court, Gym, etc.)
- View available facilities
- Manage facility details

🏆 Events Management

- Create sports events or tournaments
- Register members for events
- View event details
- Delete events

---

🛠 Technologies Used

- Java
- Android Studio
- RecyclerView
- SQLite / Room Database
- Material Design Components
- CardView
- Intent Navigation

---

🏗 App Architecture

The application follows a simple Android MVC architecture.

Android UI (Activities)
⬇
Adapters (RecyclerView)
⬇
Models (Data Classes)
⬇
Local Database (SQLite / Room)

---

🗄 Local Database Structure

The application stores all data locally using SQLite / Room Database.

Members Table

id INTEGER PRIMARY KEY
name TEXT
email TEXT
phone TEXT
membership_type TEXT

Facilities Table

id INTEGER PRIMARY KEY
facility_name TEXT
facility_type TEXT
capacity INTEGER

Events Table

id INTEGER PRIMARY KEY
event_name TEXT
event_date TEXT
location TEXT
description TEXT

---

📂 Project Structure

SportsClubManagementApp
│
├── activities
│   ├── MainActivity.java
│   ├── AddMemberActivity.java
│   ├── FacilityActivity.java
│   └── EventActivity.java
│
├── adapters
│   ├── MemberAdapter.java
│   ├── FacilityAdapter.java
│   └── EventAdapter.java
│
├── models
│   ├── Member.java
│   ├── Facility.java
│   └── Event.java
│
├── database
│   ├── DBHelper.java
│   └── DatabaseContract.java
│
└── utils
    └── Constants.java

---

⚙️ Installation

1. Clone the repository

New File at / · ajaychoudhary512/Momentum https://share.google/IzMTs79CrAmz8rn44

2. Open the project in Android Studio

3. Sync Gradle dependencies

4. Run the project on an Android Emulator or Physical Device

---

📸 Screenshots

Add application screenshots here.

Example:

- Home Screen
- Member Management
- Facility List
- Events Management

---

🚀 Future Improvements

- Firebase database integration
- Push notifications
- Online event registration
- Admin authentication
- Analytics dashboard

---

👨‍💻 Author

Ajay Choudhary

Android Developer
Java & Flutter Developer
Interested in Backend Development and AI

---

📄 License

This project is licensed under the MIT License.
