# 🧩 Order Management CLI

A simple **Command Line Interface (CLI)** system for managing products and orders — built in **Java 17** with **Gradle**.  
This project is part of a learning path to master backend development with **Java + Spring Boot**, following clean architecture and software engineering best practices.

---

## 🎯 Project Goal

The goal is to create a small but well-structured CLI application demonstrating:
- Object-Oriented Programming (OOP)
- SOLID and Clean Code principles
- Unit testing with JUnit 5 and Mockito
- Proper packaging and modular design

---

## 🧱 Features

### 🛒 Product Management
- Add new products (name, price, stock quantity)
- List all products
- Update product details
- Delete products

### 📦 Order Management
- Create a new order by selecting existing products
- Automatically calculate total price
- Update order status (`CREATED`, `PAID`, `SHIPPED`, `DELIVERED`, `CANCELED`)
- List all orders and their details

### 💾 Persistence
- In-memory data storage using lists and maps
- Future extension: file persistence (JSON or CSV)

### 💬 Command Line Interface
- Simple menu navigation:
- 1 - Manage Products
- 2 - Manage Orders
- 3 - Exit


---

## ⚙️ Technical Requirements

| Category | Requirement |
|-----------|-------------|
| **Language** | Java 17+ |
| **Build Tool** | Gradle 8.x |
| **Testing** | JUnit 5 + Mockito (≥ 80% coverage) |
| **Design** | SOLID principles, small cohesive classes |
| **Structure** | `model`, `repository`, `service`, `cli` packages |
| **Documentation** | README + UML diagram |
| **Execution** | Run with `gradle run` |
| **Logging** | `java.util.logging` instead of `System.out.println` |

---

## 🧩 Optional Enhancements

- Export data to `.csv`
- Add custom validation (e.g., price > 0, available stock)
- Custom exceptions (e.g., `ProductNotFoundException`)
- Input validation and error handling
- Persistence layer for long-term data storage

---

## 🧠 Project Structure
src/

├── main/java/com/tamy/ordermanagement/\
│ ├── Main.java\
│ ├── model/\
│ ├── repository/\
│ ├── service/\
│ └── cli/\
└── test/java/com/tamy/ordermanagement/

---

## 🧪 Testing

This project uses:
- **JUnit 5** for unit testing
- **Mockito** for mocking dependencies
- **JaCoCo** for test coverage reports

Run tests with:
```bash
gradle test

