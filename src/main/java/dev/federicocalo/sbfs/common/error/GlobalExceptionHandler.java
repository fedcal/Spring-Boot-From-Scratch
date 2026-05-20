package dev.federicocalo.sbfs.common.error;

import dev.federicocalo.sbfs.common.exception.InvalidStateTransitionException;
import dev.federicocalo.sbfs.common.exception.ProjectArchivedException;
import dev.federicocalo.sbfs.common.exception.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.net.URI;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Handler globale che traduce le eccezioni in {@link ProblemDetail} (RFC 7807).
 *
 * <p>Vantaggi del formato Problem Details:</p>
 * <ul>
 *   <li>Standard IETF — interoperabile tra client/SDK.</li>
 *   <li>Estendibile: si possono aggiungere proprietà custom senza rompere la spec.</li>
 *   <li>Spring 6 lo supporta nativamente via {@code ProblemDetail}.</li>
 * </ul>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private static final URI TYPE_NOT_FOUND = URI.create("https://federicocalo.dev/errors/not-found");
    private static final URI TYPE_VALIDATION = URI.create("https://federicocalo.dev/errors/validation");
    private static final URI TYPE_CONFLICT = URI.create("https://federicocalo.dev/errors/conflict");
    private static final URI TYPE_BAD_REQUEST = URI.create("https://federicocalo.dev/errors/bad-request");
    private static final URI TYPE_INTERNAL = URI.create("https://federicocalo.dev/errors/internal");

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleNotFound(ResourceNotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setType(TYPE_NOT_FOUND);
        problem.setTitle("Resource not found");
        problem.setProperty("resourceType", ex.getResourceType());
        problem.setProperty("identifier", ex.getIdentifier());
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
        List<Map<String, String>> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> {
                    Map<String, String> m = new LinkedHashMap<>();
                    m.put("field", fe.getField());
                    m.put("message", fe.getDefaultMessage());
                    return m;
                })
                .toList();

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Validation failed for one or more fields"
        );
        problem.setType(TYPE_VALIDATION);
        problem.setTitle("Validation error");
        problem.setProperty("errors", errors);
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler({InvalidStateTransitionException.class, ProjectArchivedException.class})
    public ProblemDetail handleConflict(RuntimeException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        problem.setType(TYPE_CONFLICT);
        problem.setTitle("Domain rule violation");
        problem.setProperty("timestamp", Instant.now());
        if (ex instanceof InvalidStateTransitionException ist) {
            problem.setProperty("from", ist.getFrom());
            problem.setProperty("to", ist.getTo());
        }
        if (ex instanceof ProjectArchivedException pa) {
            problem.setProperty("projectId", pa.getProjectId());
        }
        return problem;
    }

    @ExceptionHandler({
            HttpMessageNotReadableException.class,
            MethodArgumentTypeMismatchException.class
    })
    public ProblemDetail handleBadRequest(Exception ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Malformed request: " + ex.getMessage()
        );
        problem.setType(TYPE_BAD_REQUEST);
        problem.setTitle("Bad request");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail handleDataIntegrity(DataIntegrityViolationException ex) {
        log.warn("Data integrity violation", ex);
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                "Data integrity violation"
        );
        problem.setType(TYPE_CONFLICT);
        problem.setTitle("Constraint violation");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception ex) {
        log.error("Unhandled exception", ex);
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Unexpected error — see server logs"
        );
        problem.setType(TYPE_INTERNAL);
        problem.setTitle("Internal server error");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }
}
