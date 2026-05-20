# Step 08 — Observability con Actuator

**Obiettivo:** health check, metriche, integrazione Prometheus.

## Endpoint esposti

```yaml title="application.yml"
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
  endpoint:
    health:
      show-details: when_authorized
      probes:
        enabled: true                # liveness + readiness
```

| Endpoint | Scopo |
|---|---|
| `/actuator/health` | Health complessivo (UP/DOWN) |
| `/actuator/health/liveness` | "L'app è viva?" → restart se DOWN |
| `/actuator/health/readiness` | "L'app può ricevere traffico?" → load balancer drain |
| `/actuator/info` | Metadati app + git info |
| `/actuator/metrics` | Metriche Micrometer (JVM, HTTP, JDBC, …) |
| `/actuator/prometheus` | Metriche in formato Prometheus |

## Scraping Prometheus

```yaml title="ops/prometheus.yml"
scrape_configs:
  - job_name: sbfs-app
    metrics_path: /actuator/prometheus
    static_configs:
      - targets: ["app:8080"]
```

Avvia tutto con `docker compose up` e visita <http://localhost:9090> per esplorare le metriche.

## Differenze tra profili

In `prod` la `health` è ridotta:

```yaml title="application-prod.yml"
management:
  endpoints:
    web:
      exposure:
        include: health,info,prometheus
  endpoint:
    health:
      show-details: never
```

→ Niente leak di info interne (versioni librerie, hostname DB, …).

## Esercizi

1. :material-school: Aggiungi un `HealthIndicator` custom che verifica la disponibilità di un servizio esterno.
2. :material-school: Aggiungi un counter Micrometer per le transizioni di stato dei task.
3. :material-school-outline: Spiega differenza tra **liveness** e **readiness** in Kubernetes.

## Riferimenti nel codice

- [`application.yml`](https://github.com/fedcal/Spring-Boot-From-Scratch/blob/main/src/main/resources/application.yml)
- [`ops/prometheus.yml`](https://github.com/fedcal/Spring-Boot-From-Scratch/blob/main/ops/prometheus.yml)
