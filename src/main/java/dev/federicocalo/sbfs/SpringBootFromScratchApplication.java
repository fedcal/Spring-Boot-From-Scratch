package dev.federicocalo.sbfs;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point dell'applicazione Spring Boot From Scratch.
 *
 * <p>Espone le API REST per la gestione di progetti e dei loro task,
 * con persistenza PostgreSQL (Flyway-managed), validazione Bean Validation,
 * gestione errori in formato RFC 7807 e documentazione OpenAPI 3.1 auto-generata.</p>
 *
 * @see <a href="https://federicocalo.dev">federicocalo.dev</a>
 */
@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Spring Boot From Scratch API",
                version = "v1",
                description = "API REST per la gestione di progetti e task. Percorso didattico.",
                contact = @Contact(name = "Federico Calò", url = "https://federicocalo.dev"),
                license = @License(name = "MIT", url = "https://opensource.org/licenses/MIT")
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Local dev")
        }
)
public class SpringBootFromScratchApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootFromScratchApplication.class, args);
    }
}
