# Microfinance bank – Backend Developer Technical Test (Java)

A complete Spring Boot REST API for managing **Customers** and **Accounts** for a microfinance bank, following an N‑tier architecture (Controller → Service → Repository → Database). Includes Docker, Docker Compose, PostgreSQL, Swagger UI, and unit tests.

## Features
- Create & list customers
- Get a customer (with linked accounts)
- Create an account for an existing customer
- Get an account
- Deposit & withdraw (no overdraft allowed)
- Centralized exception handling
- OpenAPI/Swagger UI
- Unit tests for the service layer (deposit/withdraw)

## Quickstart (Docker)
> Requires Docker and Docker Compose.

```bash
cd micro-finance-bank
docker compose up --build
```

- API base URL: `http://localhost:8080/api`
- Swagger UI: `http://localhost:8080/swagger-ui`

### Useful Endpoints
- `POST /api/customers`
- `GET  /api/customers`
- `GET  /api/customers/{id}`
- `POST /api/accounts`
- `GET  /api/accounts/{id}`
- `PATCH /api/accounts/{id}/deposit`
- `PATCH /api/accounts/{id}/withdraw`

### Example Requests
Create a customer:
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Ada","lastName":"Chidera","email":"ada@example.com","phoneNumber":"+2348000000000"}'
```

Create an account for the customer (id=1):
```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"customerId":1}'
```

List all customers:
```bash
curl -X GET http://localhost:8080/api/customers?page=0&size=10
```

Deposit 500.00:
```bash
curl -X PATCH http://localhost:8080/api/accounts/1/deposit \
  -H "Content-Type: application/json" \
  -d '{"amount":500.00}'
```

Withdraw 200.00:
```bash
curl -X PATCH http://localhost:8080/api/accounts/1/withdraw \
  -H "Content-Type: application/json" \
  -d '{"amount":200.00}'
```

## Local Run (without Docker)
- Postgres running locally with database/user/password all `microfinancebank` (or set env vars)
- Java 21, Maven 3.9+
```bash
mvn spring-boot:run
```

## Tech Stack
- Java 21, Spring Boot 3.3
- Spring Web, Spring Data JPA, Validation
- PostgreSQL
- Springdoc OpenAPI
- JUnit 5, Mockito

## Assumptions
- `balance` is maintained in **BigDecimal(19,2)**.
- Account numbers are generated as 10-digit numeric strings and are unique.
- Email uniqueness is enforced on the `Customer`.
- No overdrafts are allowed; withdrawals that would produce negative balance are rejected.


## Running Tests
```bash
mvn -q test
```

---

