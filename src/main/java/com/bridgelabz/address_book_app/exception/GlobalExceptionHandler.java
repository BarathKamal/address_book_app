package com.bridgelabz.address_book_app.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Converts request validation failures into structured HTTP responses.
 * Returns field-level messages with a consistent bad-request payload.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    // Returns field-specific validation messages with HTTP 400.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        Map<String, String> fieldErrors = new LinkedHashMap<>();
        for (FieldError fieldError : exception.getBindingResult().getFieldErrors()) {
            String field = fieldError.getField();
            String message = fieldError.getDefaultMessage() == null
                    ? "Invalid value"
                    : fieldError.getDefaultMessage();

            // Prefer the required-field message when blank input violates multiple constraints.
            if (!fieldErrors.containsKey(field) || "NotBlank".equals(fieldError.getCode())) {
                fieldErrors.put(field, message);
            }
        }

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Request validation failed");
        response.put("errors", fieldErrors);

        return ResponseEntity.badRequest().body(response);
    }
}
