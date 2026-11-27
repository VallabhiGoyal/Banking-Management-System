# Banking Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![Database](https://img.shields.io/badge/Database-H2-blue)
![API](https://img.shields.io/badge/API-REST-lightgrey)

A REST-based banking application built with Java and Spring Boot. It supports account creation, deposits, withdrawals, transfers, account statements, listing accounts, and searching accounts by customer name. The backend uses Spring Data JPA and an H2 database, with validation and centralized exception handling.

## Features

- Open an account (SAVINGS or CURRENT)
- Deposit and withdraw funds
- Transfer funds between accounts
- Retrieve account transaction statements
- List accounts and search by customer name
- Account-number and email validation
- Duplicate customer-email prevention
- Amount validation (positive, maximum two decimal places, and capped amount)
- Transaction records with balance-before and balance-after values
- Transactional operations and pessimistic locking for account balance updates
- Centralized exception handling with HTTP status codes

## Tech Stack

- Java 17
- Spring Boot
- Spring MVC / REST
- Spring Data JPA / Hibernate
- H2 Database (configured in-memory)
- Jakarta Bean Validation
- Maven
- Lombok

## Project Structure

```text
Banking-Management-System/
├── backend/
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/vallabhi/bank/
│       │   ├── controller/       # REST endpoints
│       │   ├── domain/           # JPA entities and enums
│       │   ├── dto/              # Request and response records
│       │   ├── exceptions/        # Custom exceptions and advice
│       │   ├── repository/        # Spring Data repositories
│       │   ├── service/           # Service interface
│       │   ├── service/impl/      # Banking business logic
│       │   └── util/              # Validation functional interface
│       └── resources/
│           └── application.properties
└── README.md
```

## Getting Started

### Prerequisites

- JDK 17 or later
- Maven installed (the Maven wrapper scripts in this repository currently lack the wrapper configuration/JAR and may not work)

### Run the backend

1. Clone the repository:

   ```bash
   git clone https://github.com/VallabhiGoyal/Banking-Management-System.git
   cd Banking-Management-System/backend
   ```

2. Run the application using Maven:

   ```bash
   mvn spring-boot:run
   ```

   Or build and run the JAR:

   ```bash
   mvn clean package
   java -jar target/bank-0.0.1-SNAPSHOT.jar
   ```

The API runs on `http://localhost:8080` by default. The configured H2 database is in-memory, so data is not retained after the application stops.

## API Endpoints

| Method | Endpoint | Description | Request body |
|---|---|---|---|
| POST | `/api/accounts` | Open an account | `customerName`, `email`, `accountType` |
| POST | `/api/accounts/{accountNumber}/deposit` | Deposit funds | `amount`, optional `note` |
| POST | `/api/accounts/{accountNumber}/withdraw` | Withdraw funds | `amount`, optional `note` |
| POST | `/api/transfers` | Transfer between accounts | `fromAccount`, `toAccount`, `amount`, optional `note` |
| GET | `/api/accounts/{accountNumber}/statement` | Get account statement | — |
| GET | `/api/accounts` | List all accounts | — |
| GET | `/api/accounts?name={customerName}` | Search by customer name | — |

### Sample requests

#### Open an account

```http
POST /api/accounts
Content-Type: application/json
```

```json
{
  "customerName": "Jane Doe",
  "email": "jane@example.com",
  "accountType": "SAVINGS"
}
```

#### Deposit / withdraw

```http
POST /api/accounts/AC000001/deposit
Content-Type: application/json
```

```json
{
  "amount": 500.00,
  "note": "Cash deposit"
}
```

Use the corresponding `/withdraw` endpoint for withdrawals.

#### Transfer

```http
POST /api/transfers
Content-Type: application/json
```

```json
{
  "fromAccount": "AC000001",
  "toAccount": "AC000002",
  "amount": 250.00,
  "note": "Transfer"
}
```

#### Search accounts

```http
GET /api/accounts?name=Jane
```

### Account numbering

Account numbers follow the format `AC` followed by six digits (for example, `AC000001`).

## H2 Console

The H2 console is enabled in the configuration. When the application is running, access:

`http://localhost:8080/h2-console`

Use the configured connection details:

- JDBC URL: `jdbc:h2:mem:bankdb`
- Username: `sa`
- Password: *(blank)*