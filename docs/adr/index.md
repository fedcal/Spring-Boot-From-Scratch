# Architecture Decision Records

Le **ADR** registrano le decisioni architetturali prese durante lo sviluppo del progetto.

Formato basato su [Michael Nygard's ADR template](https://github.com/joelparkerhenderson/architecture-decision-record).

## Indice

| ID | Titolo | Stato |
|---|---|---|
| [ADR-0001](0001-clean-architecture.md) | Clean Architecture con package by feature | :material-check-circle: Accettato |
| [ADR-0002](0002-rfc7807-problem-details.md) | Error handling con RFC 7807 ProblemDetail | :material-check-circle: Accettato |
| [ADR-0003](0003-testcontainers-over-h2.md) | PostgreSQL reale via Testcontainers (no H2) | :material-check-circle: Accettato |

## Come scrivere una nuova ADR

1. Copia il template (sezione sotto) in `docs/adr/NNNN-titolo-kebab-case.md`.
2. Numerazione progressiva a 4 cifre.
3. Mai modificare un'ADR accettata: se cambia idea, scrivine una nuova che **superseda** la precedente.

### Template

```markdown
# ADR-NNNN: Titolo

**Stato:** Proposto | Accettato | Superato da ADR-NNNN
**Data:** YYYY-MM-DD

## Contesto
Qual è il problema? Quali forze in gioco?

## Decisione
Cosa abbiamo deciso?

## Conseguenze
Positive, negative, neutre.

## Alternative valutate
- Alt A — perché scartata
- Alt B — perché scartata
```
