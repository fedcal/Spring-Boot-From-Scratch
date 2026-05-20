package dev.federicocalo.sbfs.project;

/**
 * Stato di un progetto nel suo ciclo di vita.
 *
 * <ul>
 *   <li>{@link #ACTIVE}   — progetto in corso, può ricevere nuovi task.</li>
 *   <li>{@link #ARCHIVED} — progetto chiuso, sola lettura.</li>
 * </ul>
 */
public enum ProjectStatus {
    ACTIVE,
    ARCHIVED
}
