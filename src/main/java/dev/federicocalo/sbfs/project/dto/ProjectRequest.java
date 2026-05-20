package dev.federicocalo.sbfs.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO di input per creazione/aggiornamento di un progetto.
 */
public record ProjectRequest(
        @NotBlank @Size(max = 120) String name,
        @Size(max = 2000) String description
) {
}
