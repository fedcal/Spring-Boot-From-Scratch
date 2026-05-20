package dev.federicocalo.sbfs.task.dto;

import dev.federicocalo.sbfs.task.TaskPriority;
import dev.federicocalo.sbfs.task.TaskStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Vista esposta di un task verso l'esterno.
 */
public record TaskResponse(
        UUID id,
        UUID projectId,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDate dueDate,
        Instant createdAt,
        Instant updatedAt
) {
}
