package com.primepay.common;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);
    @ExceptionHandler(ResponseStatusException.class)
    ResponseEntity<?> status(ResponseStatusException ex, HttpServletRequest req) {
        return error(ex.getStatusCode().value(), ex.getReason(), req);
    }
    @ExceptionHandler({MethodArgumentNotValidException.class, ConstraintViolationException.class})
    ResponseEntity<?> validation(Exception ex, HttpServletRequest req) {
        return error(400, "Request validation failed", req);
    }
    @ExceptionHandler(AccessDeniedException.class)
    ResponseEntity<?> denied(Exception ex, HttpServletRequest req) { return error(403, "Forbidden", req); }
    @ExceptionHandler(Exception.class)
    ResponseEntity<?> internal(Exception ex, HttpServletRequest req) {
        log.error("Unhandled request failure correlationId={} exceptionType={}", req.getAttribute("correlationId"), ex.getClass().getName());
        return error(500, "An unexpected error occurred", req);
    }
    private ResponseEntity<?> error(int status, String message, HttpServletRequest req) {
        var body = Map.of("timestamp", Instant.now(), "status", status, "error", HttpStatus.valueOf(status).getReasonPhrase(),
                "message", message == null ? "Request failed" : message, "path", req.getRequestURI(),
                "correlationId", String.valueOf(req.getAttribute("correlationId")));
        return ResponseEntity.status(status).body(body);
    }
}
