package dev.federicocalo.sbfs.task.dto;

import dev.federicocalo.sbfs.task.TaskStatus;
import jakarta.validation.constraints.NotNull;

/**
 * Payload per la transizione di stato di un task.
 */
public record TaskStatusUpdateRequest(
        @NotNull TaskStatus status
) {
}
