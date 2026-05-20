package dev.federicocalo.sbfs.project;

import dev.federicocalo.sbfs.common.exception.ResourceNotFoundException;
import dev.federicocalo.sbfs.project.dto.ProjectRequest;
import dev.federicocalo.sbfs.project.dto.ProjectResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Service che incapsula le regole di business per i progetti.
 *
 * <p>Tutti i metodi che scrivono sono transazionali; quelli di lettura
 * dichiarano {@code readOnly = true} per ottimizzare il flush mode Hibernate.</p>
 */
@Service
@Transactional
public class ProjectService {

    private final ProjectRepository repository;
    private final ProjectMapper mapper;

    public ProjectService(ProjectRepository repository, ProjectMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProjectResponse create(ProjectRequest request) {
        Project project = new Project(request.name(), request.description());
        Project saved = repository.save(project);
        return mapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<ProjectResponse> list(ProjectStatus status, Pageable pageable) {
        Page<Project> page = (status == null)
                ? repository.findAll(pageable)
                : repository.findByStatus(status, pageable);
        return page.map(mapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ProjectResponse get(UUID id) {
        return mapper.toResponse(loadOrThrow(id));
    }

    public ProjectResponse update(UUID id, ProjectRequest request) {
        Project project = loadOrThrow(id);
        project.setName(request.name());
        project.setDescription(request.description());
        return mapper.toResponse(project);
    }

    public ProjectResponse archive(UUID id) {
        Project project = loadOrThrow(id);
        project.archive();
        return mapper.toResponse(project);
    }

    public ProjectResponse reactivate(UUID id) {
        Project project = loadOrThrow(id);
        project.reactivate();
        return mapper.toResponse(project);
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw ResourceNotFoundException.project(id);
        }
        repository.deleteById(id);
    }

    /**
     * Carica un progetto o lancia {@link ResourceNotFoundException} (404).
     * Riusato da {@code TaskService} per validare il progetto padre.
     */
    public Project loadOrThrow(UUID id) {
        return repository.findById(id).orElseThrow(() -> ResourceNotFoundException.project(id));
    }
}
