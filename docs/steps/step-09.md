# Step 09 — OpenAPI con springdoc

**Obiettivo:** documentazione API auto-generata + Swagger UI.

## Dipendenza

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.6.0</version>
</dependency>
```

## Configurazione globale

```java title="SpringBootFromScratchApplication.java"
@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "Spring Boot From Scratch API",
        version = "v1",
        description = "API REST per la gestione di progetti e task.",
        contact = @Contact(name = "Federico Calò", url = "https://federicocalo.dev"),
        license = @License(name = "MIT", url = "https://opensource.org/licenses/MIT")
    )
)
public class SpringBootFromScratchApplication { ... }
```

## Annotazioni a livello endpoint

```java
@RestController
@Tag(name = "Projects", description = "Gestione dei progetti")
public class ProjectController {

    @PostMapping
    @Operation(summary = "Crea un nuovo progetto")
    public ResponseEntity<ProjectResponse> create(@Valid @RequestBody ProjectRequest req) { ... }
}
```

## URL utili

- Spec JSON: <http://localhost:8080/v3/api-docs>
- Spec YAML: <http://localhost:8080/v3/api-docs.yaml>
- Swagger UI: <http://localhost:8080/swagger-ui.html>

## Esercizi

1. :material-school: Aggiungi esempi di request/response usando `@ExampleObject`.
2. :material-school: Esponi un secondo server in OpenAPI per la prod (`https://api.example.com`).
3. :material-school-outline: Configura uno schema di sicurezza (Bearer JWT) per future API protette.

## Riferimenti nel codice

- [`SpringBootFromScratchApplication`](https://github.com/fedcal/Spring-Boot-From-Scratch/blob/main/src/main/java/dev/federicocalo/sbfs/SpringBootFromScratchApplication.java)
- [`ProjectController`](https://github.com/fedcal/Spring-Boot-From-Scratch/blob/main/src/main/java/dev/federicocalo/sbfs/project/ProjectController.java)
