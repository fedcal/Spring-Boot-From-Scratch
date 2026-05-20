package dev.federicocalo.sbfs.task;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Repository Spring Data JPA per {@link Task}.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {

    /**
     * Lista i task di un progetto con filtri opzionali su stato e priorità.
     *
     * <p>Usa JPQL per essere DB-agnostico e per esplicitare i parametri.
     * Il {@code COUNT} query è generato automaticamente da Spring Data.</p>
     */
    @Query("""
            select t from Task t
            where t.project.id = :projectId
              and (:status is null or t.status = :status)
              and (:priority is null or t.priority = :priority)
            """)
    Page<Task> search(
            @Param("projectId") UUID projectId,
            @Param("status") TaskStatus status,
            @Param("priority") TaskPriority priority,
            Pageable pageable
    );

    long countByProjectId(UUID projectId);
}
