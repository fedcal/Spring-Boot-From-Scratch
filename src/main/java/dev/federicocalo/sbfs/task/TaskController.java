package dev.federicocalo.sbfs.task;

import dev.federicocalo.sbfs.task.dto.TaskRequest;
import dev.federicocalo.sbfs.task.dto.TaskResponse;
import dev.federicocalo.sbfs.task.dto.TaskStatusUpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

/**
 * Endpoint REST per i task.
 *
 * <p>I task vivono sempre dentro un progetto: la creazione e la lista usano
 * {@code /api/v1/projects/{projectId}/tasks}. Le operazioni su singolo task
 * usano {@code /api/v1/tasks/{id}}.</p>
 */
@RestController
@Tag(name = "Tasks", description = "Gestione dei task")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping("/api/v1/projects/{projectId}/tasks")
    @Operation(summary = "Crea un task all'interno di un progetto attivo")
    public ResponseEntity<TaskResponse> create(
            @PathVariable UUID projectId,
            @Valid @RequestBody TaskRequest request,
            UriComponentsBuilder uriBuilder
    ) {
        TaskResponse created = service.create(projectId, request);
        URI location = uriBuilder.path("/api/v1/tasks/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/api/v1/projects/{projectId}/tasks")
    @Operation(summary = "Lista paginata dei task di un progetto")
    public Page<TaskResponse> list(
            @PathVariable UUID projectId,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskPriority priority,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable
    ) {
        return service.list(projectId, status, priority, pageable);
    }

    @GetMapping("/api/v1/tasks/{id}")
    @Operation(summary = "Dettaglio task per ID")
    public TaskResponse get(@PathVariable UUID id) {
        return service.get(id);
    }

    @PutMapping("/api/v1/tasks/{id}")
    @Operation(summary = "Aggiorna campi di un task (escluso lo stato)")
    public TaskResponse update(@PathVariable UUID id, @Valid @RequestBody TaskRequest request) {
        return service.update(id, request);
    }

    @PatchMapping("/api/v1/tasks/{id}/status")
    @Operation(summary = "Transizione di stato del task (state machine controllata)")
    public TaskResponse changeStatus(
            @PathVariable UUID id,
            @Valid @RequestBody TaskStatusUpdateRequest request
    ) {
        return service.changeStatus(id, request.status());
    }

    @DeleteMapping("/api/v1/tasks/{id}")
    @Operation(summary = "Elimina un task")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
