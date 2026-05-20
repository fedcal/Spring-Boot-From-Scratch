package dev.federicocalo.sbfs.project;

import dev.federicocalo.sbfs.project.dto.ProjectResponse;
import org.springframework.stereotype.Component;

/**
 * Mapper manuale tra entità {@link Project} e DTO.
 *
 * <p>Volutamente senza MapStruct/ModelMapper: per progetti piccoli il mapping a mano
 * è più chiaro e debuggabile.</p>
 */
@Component
public class ProjectMapper {

    public ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getStatus(),
                project.getCreatedAt(),
                project.getUpdatedAt()
        );
    }
}
