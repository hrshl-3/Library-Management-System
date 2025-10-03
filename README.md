# Library Management System

This is a console-based application built in Java to manage the fundamental operations of a small library, including login functionality with database connectivity, managing books, administrators, and student records.

---

## 🚀 Features

The system allows administrators to perform key functions via the console interface:

* *User Management:* Add, view, and manage *Student* and *Admin* accounts.
* *Book Management:* Add, view, and search for *Books*.
* *Database Integration:* Connects to a MySQL database to persist all data.

---

## 🛠️ Technologies Used

* *Language:* Java
* *Database:* MySQL
* *Build Tool:* Standard Java/JDK (No external build tools like Maven or Gradle are required for this setup.)

---

## ⚙️ Setup and Installation Guide

To run this project on your local machine, follow these steps:

### 1. Prerequisites

You must have the following installed:

* *Java Development Kit (JDK):* Version 8 or higher.
* *MySQL Server:* For the database backend.
* *MySQL Connector/J:* The JDBC driver that allows Java to connect to MySQL. You will need to download the .jar file and add it to your project's classpath (e.g., place it in the lib/ folder if you choose to include it).

### 2. Database Setup

The first step is to create the database and tables required by the application.

1.  *Start your MySQL Server.*
2.  *Execute the SQL script:* Open your MySQL client (e.g., MySQL Workbench, Command Line, or DBeaver).
3.  Execute the commands found in the *LibraryDB.sql* file. This script will create the necessary Admins, Books, and Students tables.

    (Note:* If the tables already exist, running this script might cause an error, but your existing database setup should work fine.)*

### 3. Configure Database Connection

The application is configured to connect to your database via the DBConnection.java file.

1.  Open the file: src/DBConnection.java.
2.  Update the placeholder values with your actual MySQL credentials:

    java
    private static final String DB_URL = "jdbc:mysql://localhost:3306/LibraryDB"; // Verify this URL
    private static final String DB_USER = "YOUR_MYSQL_USERNAME";    // <-- CHANGE THIS
    private static final String DB_PASSWORD = "YOUR_MYSQL_PASSWORD";  // <-- CHANGE THIS
    

### 4. Compile and Run

1.  *Compile:* Compile all the .java files, ensuring the MySQL Connector/J JAR is included in the classpath.

2.  *Run:* Execute the compiled Main.class file to start the console application.

---

## 📁 Project Structure

The core files for the application are located in the src/ directory:

| File Name | Description |
| :--- | :--- |
| *Main.java* | The entry point of the application. |
| *Login.java* | Handles the initial login process for Admin or Student. |
| *Admin.java* | Defines the structure and methods for Administrator actions. |
| *Student.java* | Defines the structure and methods for Student actions. |
| *Books.java* | Handles operations related to book records. |
| *DBConnection.java* | Manages the connection to the MySQL database. |
| *ConsoleColors.java* | Utility class containing static final escape codes for colored console outputs. |
| *LibraryDB.sql* | SQL script for creating the necessary database tables. |

---

## 🤝 Contribution

If you find any issues or have suggestions, feel free to open an issue or submit a pull request!

