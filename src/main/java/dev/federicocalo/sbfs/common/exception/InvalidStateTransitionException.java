package dev.federicocalo.sbfs.common.exception;

/**
 * Eccezione lanciata quando si tenta una transizione di stato non ammessa
 * dalla state machine del dominio. Tradotta in <strong>HTTP 409 Conflict</strong>.
 */
public class InvalidStateTransitionException extends RuntimeException {

    private final String from;
    private final String to;

    public InvalidStateTransitionException(String from, String to) {
        super("Invalid status transition from '%s' to '%s'".formatted(from, to));
        this.from = from;
        this.to = to;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }
}
