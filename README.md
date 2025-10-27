# 🏦 Banking System — Onion Architecture (Spring Boot)

**Author:** Mehdi Varse  
**Role:** Senior Java Developer  
**Architecture:** Onion (Domain-Centric)  
**Tech Stack:** Java 17+, Spring Boot 3, JPA/Hibernate, Flyway, Testcontainers, Kafka (future)

---

## 🧠 Overview

This project is a modular **Banking System** built using the **Onion Architecture** pattern.  
The goal is to achieve high maintainability, testability, and flexibility in evolving business rules without being tightly coupled to frameworks or infrastructure.

The project simulates a basic banking core including:
- Account creation and management  
- Money deposit and withdrawal  
- Transaction recording and domain event publishing  

---

## 🧩 Architecture Layers

### 1. **Domain Layer (Core)**
Contains pure business logic and domain models.

- Entities: `Account`, `Transaction`
- Value Objects: `Money`, `AccountId`
- Repository Interfaces: `AccountRepository`
- Domain Events: `MoneyDeposited`, `MoneyWithdrawn`

> ❗ This layer is **independent** of frameworks and databases. It should compile without Spring Boot or JPA dependencies.

---

### 2. **Application Layer**
Contains the use cases (application services) that orchestrate domain logic.

- Classes:  
  - `AccountApplicationService`
- Responsibilities:  
  - Handling commands such as `createAccount`, `depositMoney`, `withdrawMoney`
  - Transactional orchestration between repositories and domain models
- Input/Output Models (DTOs) live here

---

### 3. **Infrastructure Layer**
Provides technical implementations for the domain interfaces.

- JPA Entities and Repositories (`SpringDataAccountRepository`)
- Adapters for external systems (messaging, persistence, external APIs)
- Database migration scripts (Flyway)

> This layer depends **on the domain**, never the other way around.

---

### 4. **API Layer (Presentation)**
Defines RESTful endpoints for external clients.

- `AccountController`
- Maps HTTP requests to application services
- Handles DTO conversion, validation, and API responses

---

## 🗂️ Project Structure

```
com.mybank.accountservice
 ├─ domain
 │   ├─ model
 │   │   ├─ Account.java
 │   │   ├─ Money.java
 │   │   └─ Transaction.java
 │   └─ repository
 │       └─ AccountRepository.java
 ├─ application
 │   ├─ service
 │   │   └─ AccountApplicationService.java
 │   └─ dto
 │       ├─ AccountDto.java
 │       └─ TransactionDto.java
 ├─ infrastructure
 │   ├─ persistence
 │   │   ├─ JpaAccountEntity.java
 │   │   ├─ AccountRepositoryAdapter.java
 │   │   └─ SpringDataAccountRepository.java
 │   └─ migration
 │       └─ V1__init.sql
 └─ api
     └─ AccountController.java
```

---

## ⚙️ Tech Stack

| Component | Technology |
|------------|-------------|
| Language | Java 17+ |
| Framework | Spring Boot 3 |
| Database | PostgreSQL |
| ORM | Hibernate / JPA |
| Migrations | Flyway |
| Testing | JUnit 5, Testcontainers |
| Build Tool | Maven |
| Messaging | Kafka (planned) |

---

## 🚀 Getting Started

### 1. Clone the repo
```bash
git clone https://github.com/<your-username>/banking-onion-architecture.git
cd banking-onion-architecture
```

### 2. Run database (via Docker)
```bash
docker run --name banking-postgres -e POSTGRES_PASSWORD=123456 -e POSTGRES_DB=banking -p 5432:5432 -d postgres:15
```

### 3. Start the app
```bash
./mvnw spring-boot:run
```

### 4. API Endpoints
| Method | Endpoint | Description |
|---------|-----------|-------------|
| `POST` | `/api/accounts` | Create a new account |
| `POST` | `/api/accounts/{id}/deposit` | Deposit money |
| `POST` | `/api/accounts/{id}/withdraw` | Withdraw money |
| `GET` | `/api/accounts/{id}` | Get account details |

---

## 🧪 Testing

Run unit and integration tests:
```bash
./mvnw clean test
```

### Test Structure
- **Unit Tests:** Business logic (pure domain)
- **Integration Tests:** JPA repositories, DB migrations
- **Web Tests:** REST endpoints with MockMvc
- **End-to-End:** Future tests using Testcontainers and Kafka mock

---

## 🏗️ Future Enhancements

- [ ] Add `Customer` and `Transaction` aggregates  
- [ ] Integrate Kafka for event-driven transaction logs  
- [ ] Implement Outbox pattern for reliable event publishing  
- [ ] Introduce Saga for multi-account transfers  
- [ ] Add OpenTelemetry tracing  
- [ ] Build a lightweight React dashboard  

---

## 📚 References
- **Onion Architecture** by Jeffrey Palermo  
- **Domain-Driven Design** by Eric Evans  
- **Clean Architecture** by Robert C. Martin  

---

## 📜 License
MIT License — feel free to fork and extend.

---

**💡 Designed and built with clean architecture principles to make banking systems truly maintainable.**
