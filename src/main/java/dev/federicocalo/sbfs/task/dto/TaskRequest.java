package dev.federicocalo.sbfs.task.dto;

import dev.federicocalo.sbfs.task.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * DTO di input per creazione e aggiornamento di un task.
 *
 * <p>{@code priority} e {@code dueDate} sono opzionali: se assenti il sistema
 * applica i default ({@link TaskPriority#MEDIUM}, nessuna scadenza).</p>
 */
public record TaskRequest(
        @NotBlank @Size(max = 200) String title,
        @Size(max = 2000) String description,
        TaskPriority priority,
        LocalDate dueDate
) {
}
