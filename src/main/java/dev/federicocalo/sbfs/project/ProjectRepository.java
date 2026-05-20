package dev.federicocalo.sbfs.project;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Repository Spring Data JPA per {@link Project}.
 *
 * <p>Espone solo i metodi necessari al service. Evita di accoppiare la
 * presentazione al model JPA: i controller usano sempre DTO.</p>
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, UUID> {

    /**
     * Lista paginata di progetti filtrata per stato.
     *
     * @param status stato da filtrare (può essere {@code null} per "tutti")
     * @param pageable parametri di paginazione
     * @return pagina di progetti
     */
    Page<Project> findByStatus(ProjectStatus status, Pageable pageable);
}
