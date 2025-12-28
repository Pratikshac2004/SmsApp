# Student Management System 🎓

A **Java Swing GUI application** that allows users to **add and view student records**
using **MySQL database connectivity (JDBC)**.

---

## 🖥️ Application Type
- Java Desktop Application
- GUI-based (Swing)
- Database-driven

---

## 🛠 Technologies Used
- Java (Swing, AWT)
- JDBC
- MySQL

---

## 📌 Features
- Main dashboard with navigation
- Add new student (Roll No, Name)
- Input validation
- View all student records
- MySQL database integration
- User-friendly GUI

---

## 🗂 Project Structure
```text
SmsApp/
│
├── src/
│ ├── App.java
│ ├── MainFrame.java
│ ├── AddFrame.java
│ └── ViewFrame.java
│
├── database/
│ └── schema.sql
│
├── screenshots/
│  ├── app-ui1.png
│  ├── app-ui2.png
│  └── app-ui3.png
│
└── README.md
```
---

## ⚙ How to Run This Project

### 1️⃣ Prerequisites
- Java JDK 8+
- MySQL Server
- MySQL Connector/J (JDBC Driver)


### 2️⃣ Database Setup
Run the SQL file located at:
database/schema.sql


### 3️⃣ Update Database Credentials
Inside `AddFrame.java` & `ViewFrame.java`, update:

```java
Connection con = DriverManager.getConnection(
  "jdbc:mysql://localhost:3306/sms_db",
  "Username",
  "Password"
);
```

### 4️⃣ Compile and Run
Make sure MySQL Connector/J JAR is in the project folder.
Replace `mysql-connector-j-<version>.jar` with the actual JAR filename you downloaded

```bash
javac -cp ".;mysql-connector-j-<version>.jar" *.java
java -cp ".;mysql-connector-j-<version>.jar" App
```

