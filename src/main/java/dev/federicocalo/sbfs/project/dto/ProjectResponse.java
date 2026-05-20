package dev.federicocalo.sbfs.project.dto;

import dev.federicocalo.sbfs.project.ProjectStatus;

import java.time.Instant;
import java.util.UUID;

/**
 * Vista esposta di un progetto verso l'esterno (REST API).
 *
 * <p>Esclude la collezione di task: i task si ottengono via
 * {@code GET /api/v1/projects/{id}/tasks} per evitare payload non delimitati.</p>
 */
public record ProjectResponse(
        UUID id,
        String name,
        String description,
        ProjectStatus status,
        Instant createdAt,
        Instant updatedAt
) {
}
