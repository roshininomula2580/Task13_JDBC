# Task 13 – JDBC (Java Database Connectivity) with MySQL

## 📌 Objective
To connect a Java application with a MySQL database using JDBC and perform
CRUD operations (Create, Read, Update, Delete).

---

## 🛠 Tools & Technologies Used
- Java (JDK 11 / 17)
- MySQL Server & MySQL Workbench
- JDBC (MySQL Connector)
- Maven
- IntelliJ IDEA
- macOS (Apple Silicon – M1)

---

## 📂 Project Structure

Task13_JDBC
├── README.md
├── pom.xml
└── src
└── jdbc
├── DBConnection.java
├── TestConnection.java
├── InsertStudent.java
├── ReadStudents.java
├── UpdateStudent.java
└── DeleteStudent.java

---

## 🗄 Database Details
- Database Name: jdbc_db
- Table Name: students

### Table Creation Query
```sql
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100)
);