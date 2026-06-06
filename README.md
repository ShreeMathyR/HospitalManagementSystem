🏥 Hospital Management System (Java + MySQL)

📌 Project Overview
The Hospital Management System is a Java-based console application that helps manage patient records using a MySQL database. It performs basic CRUD operations like adding, viewing, searching, and deleting patient data.

⚙️ Technologies Used
Java (JDK 8+)
MySQL Database
JDBC (Java Database Connectivity)
VS Code / Eclipse
MySQL Connector JAR

📂 Project Structure
Plain text
HospitalManagementSystem/
│
├── DBConnection.java
├── HospitalManagementSystem.java
├── lib/
│     └── mysql-connector-j.jar
└── README.md

🗄️ Database Setup
1. Create Database
SQL
CREATE DATABASE hospital_db;
2. Use Database
SQL
USE hospital_db;
3. Create Table
SQL
CREATE TABLE patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    gender VARCHAR(10),
    disease VARCHAR(100)
);
🔌 JDBC Connection Setup
Update DBConnection.java:
Java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:0000/hospital_db",
    "root",
    "your_password"

);

🚀 How to Run Project in VS Code
Step 1: Compile Java files
Bash
javac -cp ".;lib/mysql-connector-j-8.x.x.jar" *.java
Step 2: Run program
Bash
java -cp ".;lib/mysql-connector-j-8.x.x.jar" HospitalManagementSystem

📋 Features
✔ Add Patient Details
✔ View All Patients
✔ Search Patient by ID
✔ Delete Patient Record
✔ MySQL Database Storage
🧪 Sample Output

🏥 HOSPITAL MANAGEMENT SYSTEM

1. Add Patient
2. View Patients
3. Search Patient
4. Delete Patient
5. Exit
