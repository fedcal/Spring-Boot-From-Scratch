package dev.federicocalo.sbfs;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

/**
 * Base per integration test che hanno bisogno di un PostgreSQL reale.
 *
 * <p>Usa {@link ServiceConnection} (Spring Boot 3.1+) per evitare di settare
 * a mano le DataSource property: la magia è che la connessione viene risolta
 * dinamicamente dal container.</p>
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Testcontainers
public abstract class AbstractIntegrationTest {

    @Container
    @ServiceConnection
    static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("sbfs_test")
            .withUsername("sbfs")
            .withPassword("sbfs")
            .withReuse(true);
}
