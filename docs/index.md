---
title: Home
hide:
  - navigation
---

# Spring Boot From Scratch

**API REST per la gestione di progetti e task — costruita da zero con Spring Boot 3 e Java 21.**

[:material-rocket-launch: Quick Start](getting-started.md){ .md-button .md-button--primary }
[:material-book-open-page-variant: Guida step-by-step](steps/index.md){ .md-button }
[:material-github: Repo GitHub](https://github.com/fedcal/Spring-Boot-From-Scratch){ .md-button }

---

## Il dominio in una riga

Un'API per **gestire progetti e i loro task** con regole di business non banali: state machine controllata, archiviazione progetti, error handling standardizzato.

```mermaid
classDiagram
    class Project {
        UUID id
        String name
        String description
        ProjectStatus status
        Instant createdAt
        Instant updatedAt
    }
    class Task {
        UUID id
        String title
        String description
        TaskStatus status
        TaskPriority priority
        LocalDate dueDate
    }
    Project "1" --> "*" Task : has
```

---

## Cosa imparerai

<div class="grid cards" markdown>

-   :material-layers-triple:{ .lg .middle } **Layering Spring Boot**

    ---

    Controller → Service → Repository, DTO immutabili (records), constructor injection, separation of concerns.

-   :material-database:{ .lg .middle } **JPA + Flyway**

    ---

    Entity con relazioni LAZY, query JPQL con parametri, migration versionate, vincoli `CHECK` lato DB.

-   :material-shield-check:{ .lg .middle } **Validation + RFC 7807**

    ---

    Bean Validation al boundary, errori standardizzati come `ProblemDetail`, mai stack trace in prod.

-   :material-state-machine:{ .lg .middle } **Domain logic**

    ---

    State machine controllata nel modello, eccezioni dedicate, regole di business nel posto giusto.

-   :material-test-tube:{ .lg .middle } **Testing serio**

    ---

    Unit (JUnit + Mockito + AssertJ), slice (MockMvc, `@DataJpaTest`), Integration con **PostgreSQL reale** via Testcontainers.

-   :material-chart-line:{ .lg .middle } **Observability**

    ---

    Actuator + Micrometer + Prometheus, health probes liveness/readiness, log strutturati.

-   :material-docker:{ .lg .middle } **Docker production-ready**

    ---

    Dockerfile multi-stage layered JAR, utente non-root, healthcheck, docker-compose per stack locale.

-   :material-cog-sync:{ .lg .middle } **CI/CD GitHub Actions**

    ---

    Build & test su PR, docs su GitHub Pages, release con changelog auto, CodeQL, Dependabot.

</div>

---

## Per chi è

- :material-account-school: **Sviluppatori junior** — percorso strutturato per vedere un'applicazione Spring Boot ben fatta end-to-end.
- :material-account-tie: **Sviluppatori mid** — ripasso pattern moderni (records, virtual threads, RFC 7807, Testcontainers).
- :material-account-group: **Team** — scaffold pulito da clonare per nuovi servizi Spring Boot.

---

## Licenza

Distribuito sotto licenza [MIT](https://github.com/fedcal/Spring-Boot-From-Scratch/blob/main/LICENSE).
