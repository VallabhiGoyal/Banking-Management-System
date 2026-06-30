# 🏦 Console Banking System

![Java](https://img.shields.io/badge/Java-17+-orange)
![GitHub](https://img.shields.io/badge/GitHub-Repository-blue)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)

A menu-driven **Console Banking System** built in **Java** using **Object-Oriented Programming (OOP)** principles and a **layered architecture**. The application simulates core banking operations such as account creation, deposits, withdrawals, fund transfers, transaction history, and customer search while ensuring robust validation and exception handling.

---

## ✨ Features

- 🆕 Create a new bank account
- 💰 Deposit money
- 💸 Withdraw money
- 🔄 Transfer funds between accounts
- 📄 View account statement
- 🔍 Search accounts by customer name
- 📋 List all accounts
- ✅ Account number validation
- ✅ Email validation
- ✅ Duplicate customer prevention
- ✅ Detailed transaction history with balance tracking
- ✅ Balance before and after every transaction
- ✅ Custom exception handling
- ✅ Functional interface–based input validation
- ✅ Transactions sorted by latest first

---

## 🏗️ Architecture

The project follows a layered architecture to keep the code modular and maintainable.

```text
                +-------------------+
                |       Main        |
                |   (Console UI)    |
                +---------+---------+
                          |
                          v
                +-------------------+
                |   Service Layer   |
                | Business Logic    |
                +---------+---------+
                          |
                          v
                +-------------------+
                | Repository Layer  |
                | Data Management   |
                +---------+---------+
                          |
                          v
                +-------------------+
                |   Domain Models   |
                +-------------------+
```

---

## 🛠️ Tech Stack

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Java Streams API
- Lambda Expressions
- Functional Interfaces
- UUID
- Exception Handling
- IntelliJ IDEA
- Git
- GitHub

---

## 📂 Project Structure

```text
bank-app/
│
├── src/
│
├── app/
│   └── Main.java
│
├── domain/
│   ├── Account.java
│   ├── AccountType.java
│   ├── Customer.java
│   ├── Transaction.java
│   └── Type.java
│
├── repository/
│   ├── AccountRepository.java
│   ├── CustomerRepository.java
│   └── TransactionRepository.java
│
├── service/
│   ├── BankService.java
│   └── impl/
│       └── BankServiceImpl.java
│
├── exceptions/
│   ├── ValidationException.java
│   ├── AccountNotFoundException.java
│   └── InsufficientFundsException.java
│
├── util/
│   └── Validation.java
│
└── README.md
```

---

## 🚀 How to Run

### 1. Clone the repository

```bash
git clone https://github.com/VallabhiGoyal/Banking-Management-System.git
```

### 2. Open the project

Open the project using **IntelliJ IDEA**.

### 3. Navigate to

```text
src/app/Main.java
```

### 4. Compile and run `Main.java`

### 5. Use the console menu to perform banking operations.

---

## 📋 Application Menu

```text
1. Open Account
2. Deposit
3. Withdraw
4. Transfer
5. Account Statement
6. List Accounts
7. Search Accounts by Customer Name
0. Exit
```

---

## 📸 Sample Output

```text
Welcome to Console Bank

1) Open Account
2) Deposit
3) Withdraw
4) Transfer
5) Account Statement
6) List Accounts
7) Search Accounts by Customer Name
0) Exit

CHOOSE: 1

Customer Name:
Java

Customer Email:
java@oracle.com

Account Type:
SAVINGS

Initial Deposit:
1000

Account opened: AC000001
```

---

## 📖 Concepts Used

### Object-Oriented Programming

- Encapsulation
- Abstraction
- Layered Architecture

### Java Collections

- HashMap
- ArrayList

### Java Features

- Streams API
- Lambda Expressions
- Optional
- UUID
- Enums

### Exception Handling

- Custom Exceptions
- Validation

### Functional Programming

- Functional Interfaces

---

## 🎯 Design Principles

- Layered Architecture
- Separation of Concerns
- Single Responsibility Principle (SRP)
- Repository Pattern
- Interface-based Design

---

## ✅ Validations Implemented

- Customer name validation
- Email format validation
- Positive transaction amount validation
- Account number format validation (`AC000001`)
- Duplicate customer detection
- Self-transfer prevention
- Insufficient balance validation
- Account existence verification

---

## 📚 Key Learnings

Through this project, I gained practical experience with:

- Object-Oriented Programming (OOP)
- Layered application architecture
- Java Collections Framework
- Java Streams API
- Functional Interfaces
- Exception Handling
- Git & GitHub workflow
- Clean code organization

---

## 🌟 Project Highlights

- Clean layered architecture
- Menu-driven console application
- Custom exception handling
- Java Streams API
- Functional interface–based validation
- Enum usage
- UUID-based transaction IDs
- Detailed transaction history with balance tracking
- Search functionality using Java Streams

---

## 📈 Future Enhancements

- Persist data using JDBC and MySQL
- Build REST APIs using Spring Boot
- Integrate Spring Data JPA & Hibernate
- Add user authentication and authorization
- Export account statements
- Unit testing using JUnit 5
- Logging using SLF4J / Logback

---

## 👩‍💻 Author

**Vallabhi Goyal**

- GitHub: https://github.com/VallabhiGoyal
- LinkedIn: https://www.linkedin.com/in/vallabhi-goyal/

---

## 📄 License

This project is intended for learning and educational purposes.

---

## ⭐ Support

If you found this project helpful, consider giving it a ⭐ on GitHub!
