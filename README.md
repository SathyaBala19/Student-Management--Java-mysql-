# Student Management System - Java JDBC MySQL

A beginner-friendly Java project using JDBC to connect with MySQL and perform basic student operations.

## Features

- Add student
- View all students
- Menu-driven console program
- MySQL database connection using JDBC

## Technologies Used

- Java
- MySQL
- JDBC
- MySQL Connector/J

## Database Setup

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    department VARCHAR(50),
    marks INT
);
````

## Project Files

```text
DBConnection.java
Student.java
StudentDAO.java
Main.java
```

## How to Run

1. Create the database and table in MySQL.
2. Add MySQL Connector/J jar file to the project classpath.
3. Update MySQL username and password in `DBConnection.java`.
4. Run `Main.java`.

## Sample Menu

```text
===== Student Management System =====
1. Add Student
2. View All Students
3. Exit
```

## Purpose

This project helps beginners understand Java JDBC connection, `PreparedStatement`, DAO pattern, and basic CRUD operations.
