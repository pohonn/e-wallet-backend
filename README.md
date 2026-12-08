# 💳 E-Wallet Backend System

> A production ready E-Wallet backend simulation built with **Java** and **Spring Boot**, designed with a strong focus on **transactional consistency**, **concurrency control**, **idempotency**, **authentication (JWT)**, **rate limiting**, **caching**, and **event-driven architecture**.

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-brightgreen?style=for-the-badge&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue?style=for-the-badge&logo=postgresql)
![Redis](https://img.shields.io/badge/Redis-Caching-red?style=for-the-badge&logo=redis)
![Docker](https://img.shields.io/badge/Docker-Container-2496ED?style=for-the-badge&logo=docker&logoColor=white)

## ✨ Key Features
<!-- * **🔐 JWT Authentication & Authorization:** Stateless token-based authentication to secure protected wallet and transaction endpoints. -->
* **🚦 Rate Limiting:** Protects endpoints against brute-force attempts, spam, and burst traffic by throttling excessive requests per user
* **📒 Double-Entry Ledger System:** Tracks balance movements (`IN` / `OUT`) with `amount`, `balance_before`, and `balance_after` for full financial auditability.
* **🛡️ Idempotent APIs (Redis):** Prevents duplicate transactions caused by double-clicks or network retries using an `Idempotency-Key` stored in Redis with a configurable TTL and HTTP response snapshot caching.
* **⚡ Redis Caching:** Caches frequently read data (such as wallet/read views) with proper cache invalidation or TTL strategies to reduce database load and improve response latency.
* **👛 Multi-Wallet Support (`1:M` User to Wallet):** Separates user identity (`User`) from financial balances (`Wallet`), supporting distinct balance types (such as main cash balance and coins/points) while keeping account status (`status`) and balance (`balance`) cleanly managed.
* **🔄 Event-Driven Async Notifications:** Uses `@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)` paired with `@Async` to trigger side-effect notifications only after the database transaction is safely committed.

## 🛠️ Tech Stack

* **Language:** Java
* **Framework:** Spring Boot (Spring Web, <!-- Spring Security / JWT,--> Spring Data JPA, Spring Data Redis)
* **Database:** PostgreSQL
* **In-Memory Store:** Redis *(Idempotency, Caching, Rate Limiting)*
* **Containerization:** Docker & Docker Compose

## 🗄️ Database Schema (ERD)

The relational model consists of 4 core entities:

1. **`User`**: Stores user identity and credentials (`id`, `name`, `username`, `password`). Has a `1:M` relationship with `Wallet`.
2. **`Wallet`**: Stores wallet state and balance (`id`, `balance`, `status`). Has a `1:M` relationship with `Transaction`.
3. **`Transaction`**: Records financial transfer/top-up events (`id`, `transaction_no`, `amount`, `source_id`, `destination_id`, `date`, `status` with `{SUCCESS, FAILED}`). Has a `1:M` relationship with `Ledger`.
4. **`Ledger`**: Records mutation entries (`id`, `type` with `{IN, OUT}`, `amount`, `balance_before`, `balance_after`)

> *Note: Ephemeral operational states—such as **idempotency keys**, **caching**, and **rate-limit counters**—are handled via **Redis** with TTL so the relational database remains focused on permanent financial records and audit logs.*

![Database ERD](assets/Ewallet.drawio.png)

<!-- ## 🧠 What I Learned

- **Separating Ephemeral State from Financial Records:** Keeping idempotency keys, rate-limit counters, and cache in Redis with TTL instead of PostgreSQL prevents the core financial tables from bloating.
- **Designing for Auditability First:** Modeling a `1:M` relationship from `Transaction` to `Ledger` (`balance_before` and `balance_after`) makes it much easier to trace balance discrepancies than just updating a single `balance` column.
- **Respecting Transaction Boundaries:** Using `TransactionPhase.AFTER_COMMIT` with `@Async` ensures notifications never leak out if a database transaction rolls back.
- **Cache Invalidation Discipline:** Caching wallet reads in Redis speeds up responses, but requires strict invalidation right after balance mutations to avoid serving stale balances. -->

## 🚀 Getting Started
### Prerequisites
Make sure you have the following installed on your machine:
* **Docker** & **Docker Compose**
* **Java 21**

### Step-by-Step Setup
1. **Clone the repository**
   ```bash
   cd ewallet-backend
   git clone https://github.com/pohonn/e-wallet-backend.git

2. **Start containers with Docker Compose**
   
   Run this command in your project terminal for start and run docker :
   ```bash
   docker compose up -d

3. **Run the project**
   
   Open main file and run the main method