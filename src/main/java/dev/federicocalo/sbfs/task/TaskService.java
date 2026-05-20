package dev.federicocalo.sbfs.task;

import dev.federicocalo.sbfs.common.exception.ProjectArchivedException;
import dev.federicocalo.sbfs.common.exception.ResourceNotFoundException;
import dev.federicocalo.sbfs.project.Project;
import dev.federicocalo.sbfs.project.ProjectService;
import dev.federicocalo.sbfs.task.dto.TaskRequest;
import dev.federicocalo.sbfs.task.dto.TaskResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Service che gestisce il ciclo di vita dei task all'interno di un progetto.
 *
 * <p>Regole di business applicate qui:</p>
 * <ul>
 *   <li>Non si possono creare task su progetti archiviati.</li>
 *   <li>Le transizioni di stato sono validate dal dominio ({@code Task#changeStatus}).</li>
 *   <li>La cancellazione di un progetto cancella anche i task (cascade JPA).</li>
 * </ul>
 */
@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectService projectService;
    private final TaskMapper mapper;

    public TaskService(TaskRepository taskRepository,
                       ProjectService projectService,
                       TaskMapper mapper) {
        this.taskRepository = taskRepository;
        this.projectService = projectService;
        this.mapper = mapper;
    }

    public TaskResponse create(UUID projectId, TaskRequest request) {
        Project project = projectService.loadOrThrow(projectId);
        if (project.isArchived()) {
            throw new ProjectArchivedException(projectId);
        }
        Task task = new Task(
                project,
                request.title(),
                request.description(),
                request.priority(),
                request.dueDate()
        );
        return mapper.toResponse(taskRepository.save(task));
    }

    @Transactional(readOnly = true)
    public Page<TaskResponse> list(UUID projectId,
                                   TaskStatus status,
                                   TaskPriority priority,
                                   Pageable pageable) {
        // valida esistenza del progetto per ritornare 404 invece di pagina vuota
        projectService.loadOrThrow(projectId);
        return taskRepository.search(projectId, status, priority, pageable)
                .map(mapper::toResponse);
    }

    @Transactional(readOnly = true)
    public TaskResponse get(UUID id) {
        return mapper.toResponse(loadOrThrow(id));
    }

    public TaskResponse update(UUID id, TaskRequest request) {
        Task task = loadOrThrow(id);
        task.setTitle(request.title());
        task.setDescription(request.description());
        if (request.priority() != null) {
            task.setPriority(request.priority());
        }
        task.setDueDate(request.dueDate());
        return mapper.toResponse(task);
    }

    public TaskResponse changeStatus(UUID id, TaskStatus newStatus) {
        Task task = loadOrThrow(id);
        task.changeStatus(newStatus);
        return mapper.toResponse(task);
    }

    public void delete(UUID id) {
        if (!taskRepository.existsById(id)) {
            throw ResourceNotFoundException.task(id);
        }
        taskRepository.deleteById(id);
    }

    private Task loadOrThrow(UUID id) {
        return taskRepository.findById(id).orElseThrow(() -> ResourceNotFoundException.task(id));
    }
}
