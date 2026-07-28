# Cognizant-Deepskilling-program
# Week 1 Assignments

## 📖 Overview

This repository contains the assignments completed during **Week 1** of the **Cognizant Deep Skilling Program**. The exercises cover software design patterns, algorithm analysis, PL/SQL programming, and JUnit testing using Java and Maven.

---

## 📂 Assignments Completed

### 1. Design Patterns (Java)

Implemented the following GoF (Gang of Four) Design Patterns:

- Singleton Pattern
- Factory Method Pattern
- Builder Pattern
- Adapter Pattern
- Decorator Pattern
- Proxy Pattern
- Observer Pattern
- Strategy Pattern
- Command Pattern
- MVC Pattern
- Dependency Injection

**Key Concepts**
- Object-Oriented Programming
- Reusable Software Design
- Loose Coupling
- Design Principles

---

### 2. Algorithms and Data Structures

#### E-Commerce Product Search

Implemented:

- Linear Search
- Binary Search

Performed complexity analysis using **Big O Notation** and compared the performance of both algorithms.

#### Financial Forecasting

Developed a recursive algorithm to forecast future financial values based on annual growth rates.

**Key Concepts**
- Big O Analysis
- Recursion
- Time Complexity
- Algorithm Optimization

---

### 3. PL/SQL Programming

Implemented banking-related PL/SQL programs.

#### Control Structures

- Applied loan interest discounts for senior citizens.
- Updated VIP status for customers.
- Generated reminders for upcoming loan due dates.

#### Stored Procedures

- Processed monthly interest for savings accounts.
- Updated employee salaries using bonus percentages.
- Implemented secure fund transfer between accounts.

**Key Concepts**
- PL/SQL Blocks
- Cursors
- Loops
- Stored Procedures
- Exception Handling
- Transactions

---

### 4. JUnit Testing with Maven

Configured a Maven project and implemented unit testing using **JUnit 4.13.2**.

Implemented:

- Maven Project Setup
- Calculator Unit Testing
- Assertions
- Arrange-Act-Assert (AAA) Pattern
- Setup and Teardown Methods

**JUnit Assertions Used**

- `assertEquals()`
- `assertTrue()`
- `assertFalse()`
- `assertNull()`
- `assertNotNull()`

---
# 5. Logging Error Messages and Warning Levels using SLF4J
This project demonstrates how to use **SLF4J (Simple Logging Facade for Java)** with **Logback** to log messages at different logging levels in a Java application.
## Project Structure

```
demo
│── pom.xml
└── src
    ├── main
    │   └── java
    │       └── com
    │           └── example
    │               └── LoggingExample.java
    └── test
```

## Explanation

- **SLF4J** provides a common logging API.
- **Logback** is the logging implementation used by SLF4J.
- The application creates a logger using `LoggerFactory`.
- Different log levels (`ERROR`, `WARN`, `INFO`, and `DEBUG`) are used to record application events.

This project demonstrates how to integrate SLF4J with Logback in a Maven-based Java application and generate log messages at different logging levels. Logging helps developers debug, monitor, and maintain applications effectively.

## 🛠️ Technologies Used

- Java
- Maven
- JUnit 4.13.2
- Oracle SQL / Oracle Live SQL
- VS Code
- Git & GitHub

---

## 📁 Project Structure

```text
Week-1
│
├── DesignPatterns
│   ├── Singleton
│   ├── FactoryMethod
│   ├── Builder
│   ├── Adapter
│   ├── Decorator
│   ├── Proxy
│   ├── Observer
│   ├── Strategy
│   ├── Command
│   ├── MVC
│   └── DependencyInjection
│
├── Algorithms_DS
│   ├── E-commerce Search
│   └── Financial Forecasting
│
├── PL_SQL
│   ├── Control Structures
│   └── Stored Procedures
│
└── JUnit5
    └── demo
```

---

## ▶️ How to Run

### Java Programs

```bash
javac *.java
java ClassName
```

### Maven (JUnit)

```bash
mvn clean test
```

### PL/SQL

Run the SQL scripts using:

- Oracle SQL Developer
- Oracle Live SQL

---

## 🎯 Learning Outcomes

Through these assignments, I gained practical experience in:

- Object-Oriented Design
- Software Design Patterns
- Algorithm Design and Analysis
- Java Programming
- PL/SQL Programming
- Database Procedures
- Unit Testing with JUnit
- Maven Build Management
- Clean Code and Software Engineering Best Practices

---

## 👩‍💻 Author

**Monika Jalla**

B.Tech – Computer Science Engineering (Big Data Analytics)

SRM University – AP

Cognizant Deep Skilling Program