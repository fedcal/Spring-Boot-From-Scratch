# Contribuire a Spring Boot From Scratch

Grazie per il tuo interesse! Questa guida descrive il workflow di contribuzione.

## Indice

- [Code of Conduct](#code-of-conduct)
- [Come contribuire](#come-contribuire)
- [Workflow branch](#workflow-branch)
- [Convenzione commit](#convenzione-commit)
- [Standard di codice](#standard-di-codice)
- [Testing](#testing)
- [Pull Request](#pull-request)
- [Segnalare un bug](#segnalare-un-bug)

## Code of Conduct

Questo progetto adotta il [Contributor Covenant](./CODE_OF_CONDUCT.md). Partecipando ti
impegni a rispettarlo.

## Come contribuire

1. **Discuti prima** — apri una issue per discutere proposte non banali prima di scrivere
   codice. Per fix piccoli puoi andare diretto al PR.
2. **Fork & branch** — crea un branch dedicato dal `main` aggiornato.
3. **Sviluppa con test** — segui TDD quando possibile; la copertura minima richiesta è 80%.
4. **Apri PR** — descrivi il "perché" più che il "cosa". Link alla issue di riferimento.

## Workflow branch

Il repository ha due categorie di branch:

| Categoria | Pattern | Scopo |
|---|---|---|
| **Checkpoint didattici** | `step-NN-descrizione` | Snapshot stabile del progetto a un dato step. Mai modificati dopo il rilascio. |
| **Contributi** | `feature/*`, `fix/*`, `docs/*`, `chore/*` | Branch effimeri che vengono mergiati in `main` e poi cancellati. |

I branch `step-*` sono **preservati** come riferimento didattico — non vengono mai cancellati.

## Convenzione commit

Usiamo [Conventional Commits](https://www.conventionalcommits.org/):

```
<type>(<scope>): <subject>

<body opzionale>

<footer opzionale>
```

Tipi accettati: `feat`, `fix`, `refactor`, `docs`, `test`, `chore`, `perf`, `ci`, `build`.

Esempi:
```
feat(task): add filtering by status
fix(security): correct JWT expiration validation
docs(adr): add ADR-0003 on transactional boundary
```

## Standard di codice

- **Java 21**, sintassi moderna (records, pattern matching, virtual threads dove sensato).
- **Spring Java Format** enforced via plugin Maven.
- **Constructor injection**, mai field injection.
- **Records** per DTO immutabili.
- **Bean Validation** a system boundaries (controller).
- File piccoli e focalizzati (< 400 righe tipico, 800 max).
- Niente mutazione di stato condiviso, niente field statici mutabili.

## Testing

- **Unit test** con JUnit 5 + Mockito per logica di dominio.
- **Slice test** (`@WebMvcTest`, `@DataJpaTest`) per layer specifici.
- **Integration test** con Testcontainers + PostgreSQL reale (no H2 in-memory).
- Coverage minimo: **80%** enforced via JaCoCo nel build.
- Esegui prima di pushare: `./mvnw verify`

## Pull Request

Prima di aprire una PR, verifica:

- [ ] `./mvnw verify` passa localmente
- [ ] Coverage non scende sotto 80%
- [ ] Sono presenti test per il nuovo codice
- [ ] La documentazione (`docs/`) è aggiornata se cambi API o comportamento
- [ ] Il commit segue Conventional Commits
- [ ] Hai aggiunto/aggiornato un ADR se la modifica è architetturale

Le PR vengono mergiate via **squash merge** per mantenere la history lineare.

## Segnalare un bug

Usa il template "Bug report" nelle issue. Includi:

- Versione (commit SHA o tag)
- Step per riprodurre
- Comportamento atteso vs. osservato
- Log/stack trace
- Ambiente (OS, JDK, Docker version)

Per vulnerabilità di sicurezza vedi [SECURITY.md](./SECURITY.md).
