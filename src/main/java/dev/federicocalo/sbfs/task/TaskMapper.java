package dev.federicocalo.sbfs.task;

import dev.federicocalo.sbfs.task.dto.TaskResponse;
import org.springframework.stereotype.Component;

/**
 * Mapper Task ↔ DTO.
 */
@Component
public class TaskMapper {

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getProject().getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
