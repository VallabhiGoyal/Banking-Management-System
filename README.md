# Banking Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![React](https://img.shields.io/badge/React-19-blue)
![Database](https://img.shields.io/badge/Database-H2-blue)
![API](https://img.shields.io/badge/API-REST-lightgrey)

A full-stack Banking Management System built using **Java, Spring Boot, React, and H2 Database**. The application provides banking operations including account creation, deposits, withdrawals, fund transfers, transaction statements, and account search.

The backend follows a layered architecture with REST APIs, Spring Data JPA, validation, transactional operations, and centralized exception handling. The frontend provides an interactive interface for managing accounts and performing banking operations.

## Features

- **Account Management**
  - Open Savings or Current accounts.
  - View all accounts.
  - Search accounts by customer name.

- **Banking Operations**
  - Deposit funds.
  - Withdraw funds with insufficient-balance validation.
  - Transfer funds between accounts.

- **Transaction Statements**
  - View account transaction history.
  - Track transaction amounts and balance before and after transactions.
  - View transaction details and notes.

- **Validation & Error Handling**
  - Account number validation.
  - Email validation and duplicate-email prevention.
  - Amount validation (positive values, maximum two decimal places, and amount limit).
  - Centralized exception handling with appropriate HTTP status codes.

- **Backend Reliability**
  - Transactional banking operations.
  - Pessimistic locking for account balance updates.
  - Lock ordering during transfers to reduce deadlock risk.

- **Frontend**
  - React-based user interface.
  - Client-side validation.
  - Loading, success, and error states.
  - Navigation between banking operations.

## Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- H2 Database
- Jakarta Bean Validation
- Maven
- Lombok

### Frontend
- React 19
- JavaScript (ES6+)
- React Router
- Axios
- Vite
- CSS

## Project Structure

```text
Banking-Management-System/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/vallabhi/bank/
│   │   │   │   ├── controller/
│   │   │   │   ├── domain/
│   │   │   │   ├── dto/
│   │   │   │   ├── exceptions/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   └── util/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── api/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── utils/
│   │   ├── App.jsx
│   │   └── main.jsx
│   ├── package.json
│   └── vite.config.js
│
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

- Java 17 or later
- Maven
- Node.js
- npm

### 1. Clone the repository

```bash
git clone https://github.com/VallabhiGoyal/Banking-Management-System.git
cd Banking-Management-System
```

### 2. Run the Backend

Navigate to the backend directory:

```bash
cd backend
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

Alternatively, build the application:

```bash
mvn clean package
```

Then run the generated JAR:

```bash
java -jar target/bank-0.0.1-SNAPSHOT.jar
```

The backend runs at:

`http://localhost:8080`

### 3. Run the Frontend

Open another terminal and navigate to the frontend directory from the project root:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

The frontend runs at:

`http://localhost:5173`

The Vite development server proxies API requests from `/api` to the Spring Boot backend running on port 8080.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/accounts` | Open a new account |
| GET | `/api/accounts` | Retrieve all accounts |
| GET | `/api/accounts?name={customerName}` | Search accounts by customer name |
| POST | `/api/accounts/{accountNumber}/deposit` | Deposit funds |
| POST | `/api/accounts/{accountNumber}/withdraw` | Withdraw funds |
| POST | `/api/transfers` | Transfer funds between accounts |
| GET | `/api/accounts/{accountNumber}/statement` | Retrieve transaction statement |

## Sample API Requests

### Open an Account

**POST** `/api/accounts`

```json
{
  "customerName": "Jane Doe",
  "email": "jane@example.com",
  "accountType": "SAVINGS"
}
```

### Deposit / Withdraw

**POST** `/api/accounts/AC000001/deposit`

```json
{
  "amount": 500.00,
  "note": "Cash deposit"
}
```

For withdrawals, use the corresponding `/withdraw` endpoint.

### Transfer Funds

**POST** `/api/transfers`

```json
{
  "fromAccount": "AC000001",
  "toAccount": "AC000002",
  "amount": 250.00,
  "note": "Transfer"
}
```

### Search Accounts

**GET** `/api/accounts?name=Jane`

### Retrieve Statement

**GET** `/api/accounts/AC000001/statement`

## Account Number Format

Account numbers follow the format:

`AC` followed by six digits.

Example: `AC000001`

## Database

The project uses an H2 in-memory database.

| Property | Value |
|---|---|
| Database | H2 |
| JDBC URL | `jdbc:h2:mem:bankdb` |
| Username | `sa` |
| Password | Empty |
| Persistence | In-memory |

The database is reset when the backend application restarts.

### H2 Console

The H2 console is available at:

`http://localhost:8080/h2-console`

Use the following connection details:

- JDBC URL: `jdbc:h2:mem:bankdb`
- Username: `sa`
- Password: Leave blank

## Future Improvements

- Persistent database integration.
- Authentication and authorization.
- Improved UI and responsive design.
- Automated backend testing.
- Deployment.

---