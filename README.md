# Student Management System

A console-based Student Management System developed using Java, MySQL, JDBC and Maven.

## About the Project

The Student Management System is designed to manage student records efficiently. It allows users to add, view, update and delete student information through a menu-driven application.

## Technologies Used

- Java
- MySQL
- JDBC
- Apache Maven
- Git and GitHub
- Visual Studio Code

## Features

- Add new student records
- View all student records
- Update existing student details
- Delete student records
- Menu-driven console interface
- MySQL database connectivity

## Project Screenshots

### Main Menu
![Main Menu](screenshots/student-management-menu.png)

### Add Student
![Add Student](screenshots/add-student.png)

### View Students
![View Students](screenshots/view-students.png)

## Database Structure

**Database name:** `student_management`

**Table name:** `student`

| Column | Data Type |
|---|---|
| id | INT (Primary Key, Auto Increment) |
| name | VARCHAR(100) |
| email | VARCHAR(100) |
| age | INT |
| course | VARCHAR(100) |

## Project Structure

```text
student-management/
├── src/
│   ├── main/java/com/student/
│   │   ├── App.java
│   │   ├── DBConnection.java
│   │   ├── ViewStudents.java
│   │   ├── UpdateStudent.java
│   │   └── DeleteStudent.java
│   └── test/java/com/student/
│       └── AppTest.java
├── .gitignore
└── pom.xml
```

## Requirements

- Java JDK
- Apache Maven
- MySQL Server
- MySQL Connector/J dependency

## Setup Instructions

1. Clone this repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project folder:

```bash
cd student-management
```

3. Create the MySQL database and `student` table using the structure described above.

4. Configure your MySQL password as a Windows user environment variable named `DB_PASSWORD`.

5. Compile the project:

```bash
mvn clean compile
```

6. Run the application:

```bash
mvn exec:java "-Dexec.mainClass=com.student.App"
```

## Learning Outcomes

- Java application development
- Database connectivity using JDBC
- SQL CRUD operations
- PreparedStatement usage
- Maven project management
- Git and GitHub version control

## Author

Developed as a learning project to practice Java application development and database management.