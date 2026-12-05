# FitFlow

Backend for a fitness center: members, staff, memberships, class bookings and payments.
A learning project built with real industry practices (tests, CI, migrations, security).

## Tech stack

Java 25 · Spring Boot 4 · PostgreSQL 18 · Maven (wrapper) · Docker Compose · JUnit, AssertJ, Mockito

## Prerequisites

- JDK 25 (Temurin)
- Docker Desktop

No Maven install needed: the project uses the Maven Wrapper (`./mvnw`).

## Run locally

1. Create your env file and set a password:
   ```bash
   cp .env.example .env
   ```
   Then set `POSTGRES_PASSWORD` in `.env`.
2. Start Postgres:
   ```bash
   docker compose up -d
   ```
3. Start the app:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Check it:
   - http://localhost:8080/ping
   - http://localhost:8080/actuator/health

## Test

```bash
./mvnw verify
```

Postgres must be running for now; Testcontainers will remove that need in Sprint 2.

## Project status

Sprint 0: project foundation (Spring Boot, Postgres, health checks, smoke test).