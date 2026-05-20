package dev.federicocalo.sbfs.common.exception;

import java.util.UUID;

/**
 * Eccezione lanciata quando si tenta di modificare/aggiungere task a un progetto archiviato.
 * Tradotta in <strong>HTTP 409 Conflict</strong>.
 */
public class ProjectArchivedException extends RuntimeException {

    private final UUID projectId;

    public ProjectArchivedException(UUID projectId) {
        super("Project '%s' is archived and cannot accept new tasks".formatted(projectId));
        this.projectId = projectId;
    }

    public UUID getProjectId() {
        return projectId;
    }
}
