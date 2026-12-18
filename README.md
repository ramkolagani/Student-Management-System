# Student Management System

## Project Overview
The Student Management System is a Java-based console application developed to manage student records efficiently. It allows users to add, view, search, update, and delete student information using a MySQL database.

## Technologies Used
- Java (Core Java)
- MySQL
- JDBC (Java Database Connectivity)
- Eclipse IDE

## Features
- Add new student records.
- View all student records.
- Search students using Student ID.
- Update existing student details.
- Delete student records.
- Validate user inputs.
- Prevent duplicate student IDs.

## Project Structure

```text
StudentManagementSystem
│
└── src
    └── com.sms
        ├── Student.java
        ├── StudentService.java
        ├── StudentDAO.java
        ├── DBConnection.java
        └── Main.java
```

## Database
- Database: student_management
- Table: students
- Stores student ID, name, and age.

## How to Run
1. Clone or download this repository.
2. Import the project into Eclipse IDE.
3. Add the MySQL Connector/J library.
4. Create the MySQL database and students table.
5. Configure your MySQL username and password in DBConnection.java.
6. Run Main.java.

## CRUD Operations
- Create – Add student details.
- Read – View and search student records.
- Update – Modify existing student details.
- Delete – Remove student records.

## Author
Java Developer | Aspiring Java Full Stack Developer

## Screenshots

### Main Menu
![Main Menu](screenshots/screenshots/01-main-menu.webp)

### Add Student
![Add Student](screenshots/screenshots/02-add-student.webp)

### View Students
![View Students](screenshots/screenshots/03-view-students.webp)

### Search Student
![Search Student](screenshots/screenshots/04-search-student.webp)

### Update Student
![Update Student](screenshots/screenshots/05-update-student.webp)

### Delete Student
![Delete Student](screenshots/screenshots/06-delete-student.webp)
