package dev.federicocalo.sbfs.project;

import dev.federicocalo.sbfs.project.dto.ProjectRequest;
import dev.federicocalo.sbfs.project.dto.ProjectResponse;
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
 * Endpoint REST per la gestione dei progetti.
 *
 * <p>Espone CRUD completo + azioni di transizione di stato (archive / reactivate).</p>
 */
@RestController
@RequestMapping("/api/v1/projects")
@Tag(name = "Projects", description = "Gestione dei progetti")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Crea un nuovo progetto")
    public ResponseEntity<ProjectResponse> create(
            @Valid @RequestBody ProjectRequest request,
            UriComponentsBuilder uriBuilder
    ) {
        ProjectResponse created = service.create(request);
        URI location = uriBuilder.path("/api/v1/projects/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    @Operation(summary = "Lista paginata dei progetti, opzionalmente filtrata per stato")
    public Page<ProjectResponse> list(
            @RequestParam(required = false) ProjectStatus status,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable
    ) {
        return service.list(status, pageable);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Dettaglio progetto per ID")
    public ProjectResponse get(@PathVariable UUID id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Aggiorna nome e descrizione del progetto")
    public ProjectResponse update(@PathVariable UUID id, @Valid @RequestBody ProjectRequest request) {
        return service.update(id, request);
    }

    @PostMapping("/{id}/archive")
    @Operation(summary = "Archivia un progetto (idempotente)")
    public ProjectResponse archive(@PathVariable UUID id) {
        return service.archive(id);
    }

    @PostMapping("/{id}/reactivate")
    @Operation(summary = "Riattiva un progetto archiviato")
    public ProjectResponse reactivate(@PathVariable UUID id) {
        return service.reactivate(id);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina definitivamente un progetto e tutti i suoi task")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
