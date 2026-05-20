package dev.federicocalo.sbfs.common.exception;

import java.util.UUID;

/**
 * Eccezione lanciata quando una risorsa identificata da ID non esiste.
 * Viene tradotta in <strong>HTTP 404</strong> dal {@code GlobalExceptionHandler}.
 */
public class ResourceNotFoundException extends RuntimeException {

    private final String resourceType;
    private final String identifier;

    public ResourceNotFoundException(String resourceType, String identifier) {
        super("%s with id '%s' not found".formatted(resourceType, identifier));
        this.resourceType = resourceType;
        this.identifier = identifier;
    }

    public static ResourceNotFoundException project(UUID id) {
        return new ResourceNotFoundException("Project", id.toString());
    }

    public static ResourceNotFoundException task(UUID id) {
        return new ResourceNotFoundException("Task", id.toString());
    }

    public String getResourceType() {
        return resourceType;
    }

    public String getIdentifier() {
        return identifier;
    }
}
