package dev.federicocalo.sbfs.task;

import java.util.Set;

/**
 * Stati di un task. Le transizioni valide sono controllate dal dominio.
 *
 * <pre>
 *  TODO ──► IN_PROGRESS ──► DONE
 *   ▲           │              │
 *   └───────────┴──────────────┘  (riapertura sempre verso TODO)
 * </pre>
 */
public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE;

    /**
     * Verifica se la transizione dallo stato corrente a {@code target} è ammessa.
     */
    public boolean canTransitionTo(TaskStatus target) {
        if (target == null || target == this) {
            return false;
        }
        return ALLOWED.getOrDefault(this, Set.of()).contains(target);
    }

    private static final java.util.Map<TaskStatus, Set<TaskStatus>> ALLOWED = java.util.Map.of(
            TODO, Set.of(IN_PROGRESS, DONE),
            IN_PROGRESS, Set.of(TODO, DONE),
            DONE, Set.of(TODO)
    );
}
