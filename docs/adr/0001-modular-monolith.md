# ADR-0001: Modular monolith

Status: Accepted
Date: 2026-12-07

## Context

FitFlow is built by one developer, about 6 hours a week, as a backend learning project.
We need clear business areas that can be changed and tested on their own, without
operational overhead, and we want the option to split a part out later if it ever needs it.

Options considered:

- **Microservices.** Each business area becomes its own application with its own
  deployment and database, talking over the network (HTTP or Kafka). Those calls can
  fail or be slow, there are no transactions across services, and many apps must be
  deployed and monitored. Microservices pay off when many teams need to release
  independently or parts must scale separately; FitFlow has neither. A wrong boundary
  is also expensive to fix across services (API and data migration).
- **Monolith, package by layer.** One app with `controller`, `service` and `repository`
  packages. Every feature is spread across all of them, and nothing stops any class from
  calling any other, so business boundaries are invisible and the code drifts into a
  ball of mud.
- **Modular monolith.** One app, split inside by business area.

## Decision

We will build FitFlow as a modular monolith: one application, one jar, one deployment
and one database, split by business area instead of technical layer.

The modules are `identity`, `members` and `staff`. Each module:

- exposes a small public API in its root package; other modules call only that,
- keeps its `api`, `application`, `domain` and `infrastructure` subpackages internal;
  other modules must not use them,
- owns its data: other modules don't query its tables or use its entities, and refer
  to its records by id.

## Consequences

Positive:

- No network costs: calls between modules are method calls, one database transaction
  can cover a whole use case, and there is one app to deploy and monitor.
- A wrong boundary is cheap to fix: moving classes between packages is a refactor in
  one commit.
- A module that only talks through its API and owns its data can be extracted into a
  service later if needed.

Negative:

- Java packages are flat, so internal layer classes must be `public`. The compiler
  can't enforce the boundaries; they are a team rule. Sprint 1 adds an architecture
  test so that breaking them fails the build, locally and in CI. This costs some
  discipline but catches violations at development time.
- That test sees only Java dependencies. Raw SQL against another module's tables is
  not detected and must be caught in code review.
- One shared database makes cross-module joins tempting.
- The whole app is deployed and scaled as one unit.