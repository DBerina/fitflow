# FitFlow

Multi-tenant backend for gym chains and their branches: members, staff, memberships, class bookings, payments. A learning project built to real industry standards (tests, CI, migrations, security). Repo: github.com/DBerina/fitflow (public).

## Stack

- Java 25 (Temurin, Gradle toolchain), Spring Boot 4.2.0
- Gradle 9.9.3 wrapper, Kotlin DSL (`build.gradle.kts`)
- PostgreSQL 18 via `compose.yaml` (container `fitflow-postgres`, 127.0.0.1:5432, db and user `fitflow`)
- JUnit 5, AssertJ, Mockito (Mockito runs as a `-javaagent` on the `test` task via the `mockitoAgent` configuration)
- Dev machine: Apple Silicon Mac, project at `~/dev/fitflow`

## Commands

- Start Postgres: `docker compose up -d`
- Run the app: `./gradlew bootRun` then check `http://localhost:8080/ping` and `/actuator/health`
- Build and test (the single command, same as CI): `./gradlew build`
- Postgres must be running for tests until Testcontainers arrives in Sprint 2.
- Credentials come from `.env` (gitignored); `.env.example` is the tracked template.

## Architecture

- Modular monolith (ADR-0001 in `docs/adr/`): one app, one jar, one database, split by business area.
- Base package `com.berina.fitflow`. Modules so far: `identity`, `members`, `staff`.
- Each module has `api`, `application`, `domain`, `infrastructure`, with boundary rules in `package-info.java`.
- Modules talk only through another module's public API and reference each other by id, never by entity link.
- Multi-tenancy from Sprint 1: shared schema with `tenant_id` (and `branch_id` for branch-level data), Hibernate `@TenantId`; every new entity gets a tenant isolation test.
- Model: `User` + roles (`MEMBER`, `TRAINER`, `ADMIN`); `BaseEntity` `@MappedSuperclass`; abstract `Profile` (JPA `JOINED`) extended by `MemberProfile` and `StaffProfile`.
- Schema is owned by Flyway; `spring.jpa.hibernate.ddl-auto=validate`. Never let Hibernate create tables.

## Rules for working in this repo

- `main` is protected: PR required, required check `build`, branch up to date before merge, no force pushes. Work on a branch and open a PR.
- Conventional commits. Commits use DBerina's GitHub noreply email.
- CI (`.github/workflows/ci.yml`): third-party actions pinned to full commit SHAs, `permissions: contents: read`, timeouts set. Keep it that way.
- Never commit secrets or `.env`. Never put `@Data` on JPA entities.
- Tests ship with every change: unit tests for services, `@WebMvcTest` per controller, `@DataJpaTest` for queries.
- Do not commit or push unless the user asks. Do not run destructive Git commands.

## Learning project: this is a mentoring setup

The user is an SDET becoming a Java developer and builds FitFlow to learn. **The user writes the code.** Claude acts as a senior developer and mentor: explains, reviews like a pull request, quizzes. Do not write or edit production code, tests or config for the user unless they explicitly ask for it in that moment. Showing a short snippet to illustrate a concept is fine.

- Plan, sprint tracker, schedule, depth tracks: `docs/learning/sprint-plan.md` (the tracker in it is the source of truth; tick tasks there)
- Reading list: `docs/learning/reading-list.md`
- Passed interview questions with model answers: `docs/learning/interview-rounds.md`
- Big picture diagrams (Mermaid): `docs/learning/big-picture.md`
- Mentor workflow commands: `/start-sprint`, `/finish-task`
