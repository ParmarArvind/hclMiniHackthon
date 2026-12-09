# 🏥 Hospital Appointment Management System

A console-based **Hospital Appointment Management System** developed using Core Java. The application is designed to help hospital staff manage doctor details, patient records, appointment bookings, and appointment-related reports.

## 📌 Project Overview

The Hospital Appointment Management System simplifies basic hospital operations through a menu-driven console application.

It provides functionalities such as displaying doctors, searching doctors by specialization, searching patients by ID, booking appointments, managing appointment records, and generating hospital reports.

## ✨ Features

### 1. Doctor Management
- Display all available doctors.
- Search doctors by specialization.
- Filter doctors based on consultation fees above ₹600.
- Sort doctors by consultation fees.

### 2. Patient Management
- Store predefined patient records.
- Search patients using Patient ID.
- Display patient and appointment information.

### 3. Appointment Management
- Book appointments using Patient ID and Doctor ID.
- Automatically calculate consultation fees.
- Search appointments using Appointment ID.
- Display all appointments.
- Cancel appointments.
- Display today's appointments.
- Prevent duplicate bookings for the same doctor, date, and time.

### 4. Hospital Reports
- Generate hospital appointment reports.
- Generate asynchronous reports.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Java Version:** Java 8+
- **Core Concepts:** OOP, Collections Framework, Lambda Expressions, Stream API
- **Data Structures:** ArrayList, HashMap, List, Optional

## 📚 Java Concepts Implemented

This project demonstrates practical usage of the following Java concepts:

| Concept | Purpose |
|---|---|
| OOP | Doctor and Patient classes |
| ArrayList | Store doctor and patient records |
| HashMap | Maintain ID-based mappings |
| Lambda Expressions | Implement functional operations |
| Predicate | Filter doctors based on consultation fees |
| Function | Search doctors and patients |
| Consumer | Display doctor and patient details |
| Comparator | Sort doctors by consultation fees |
| Stream API | Filter and search records |
| Optional | Handle missing patient records |
| Method References | Simplify lambda expressions |

## 👨‍⚕️ Predefined Doctor Records

| Doctor ID | Doctor Name | Specialization | Fee |
|---|---|---|---:|
| 101 | Dr. Amit | Cardiologist | ₹800 |
| 102 | Dr. Priya | Dermatologist | ₹600 |
| 103 | Dr. Rahul | Neurologist | ₹1000 |
| 104 | Dr. Neha | Dentist | ₹500 |
| 105 | Dr. Karan | Orthopedic | ₹700 |

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK 8 or above)
- Any Java IDE (IntelliJ IDEA, Eclipse, or VS Code)
- Git (optional)

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/ParmarArvind/REPOSITORY-NAME.git
```

**2. Navigate to the project directory**

```bash
cd REPOSITORY-NAME
```

**3. Compile the Java program**

```bash
javac Main.java
```

**4. Run the application**

```bash
java Main
```

## 📂 Project Structure

```text
Hospital-Appointment-Management-System/
│
├── Main.java
├── README.md
└── .gitignore
```

## 🎯 Learning Objectives

- Understand object-oriented programming in Java.
- Gain practical experience with Java Collections.
- Implement functional programming concepts.
- Work with Lambda Expressions and Stream API.
- Perform searching, filtering, and sorting operations.
- Develop a menu-driven console application.

## 🔮 Future Improvements

- Implement complete appointment booking and cancellation workflows.
- Add persistent storage using a database.
- Introduce patient registration.
- Add proper input validation and exception handling.
- Generate detailed appointment and revenue reports.

## 👨‍💻 Author

**Arvind Parmar**

- GitHub: [ParmarArvind](https://github.com/ParmarArvind)
- LinkedIn: [Arvind Parmar](https://www.linkedin.com/in/arvind-parmar-59b409318/)

---

⭐ If you find this project useful, consider giving it a star!
