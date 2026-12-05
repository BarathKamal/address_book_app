package com.bridgelabz.address_book_app.exception;

import com.bridgelabz.address_book_app.controller.AddressBookController;
import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests structured responses for request validation failures.
 * Checks status codes, message fallback, field mapping, and priority rules.
 */
class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    // Verifies validation failures return HTTP 400.
    @Test
    void validationFailureReturnsBadRequest() throws Exception {
        ResponseEntity<Map<String, Object>> response = handler.handleValidationErrors(
                invalidRequest(bindingResult(new FieldError("dto", "name", null, false,
                        new String[]{"Pattern"}, null, "Name is invalid"))));
        assertEquals(400, response.getStatusCode().value());
    }

    // Verifies validation failures include a stable response message.
    @Test
    void validationFailureIncludesRequestMessage() throws Exception {
        ResponseEntity<Map<String, Object>> response = handler.handleValidationErrors(
                invalidRequest(bindingResult(new FieldError("dto", "name", null, false,
                        new String[]{"NotBlank"}, null, "Name is required"))));
        assertEquals("Request validation failed", response.getBody().get("message"));
    }

    // Verifies field errors are returned under their field name.
    @Test
    void validationFailureIncludesFieldError() throws Exception {
        ResponseEntity<Map<String, Object>> response = handler.handleValidationErrors(
                invalidRequest(bindingResult(new FieldError("dto", "name", null, false,
                        new String[]{"NotBlank"}, null, "Name is required"))));
        assertEquals("Name is required", errorsFrom(response).get("name"));
    }

    // Verifies the required-field message takes priority over format errors.
    @Test
    void requiredMessageTakesPriority() throws Exception {
        BeanPropertyBindingResult result = bindingResult(
                new FieldError("dto", "name", null, false, new String[]{"Pattern"}, null,
                        "Name must contain letters"),
                new FieldError("dto", "name", null, false, new String[]{"NotBlank"}, null,
                        "Name is required"));
        ResponseEntity<Map<String, Object>> response =
                handler.handleValidationErrors(invalidRequest(result));
        assertEquals("Name is required", errorsFrom(response).get("name"));
    }

    // Verifies a missing validation message uses the fallback text.
    @Test
    void missingMessageUsesFallback() throws Exception {
        ResponseEntity<Map<String, Object>> response = handler.handleValidationErrors(
                invalidRequest(bindingResult(new FieldError("dto", "name", null, false,
                        null, null, null))));
        assertEquals("Invalid value", errorsFrom(response).get("name"));
    }

    // Verifies validation errors for separate fields are all retained.
    @Test
    void validationFailureIncludesMultipleFields() throws Exception {
        BeanPropertyBindingResult result = bindingResult(
                new FieldError("dto", "name", null, false, null, null, "Name is required"),
                new FieldError("dto", "email", null, false, null, null, "Email is invalid"));
        ResponseEntity<Map<String, Object>> response =
                handler.handleValidationErrors(invalidRequest(result));
        assertEquals(2, errorsFrom(response).size());
        assertEquals("Email is invalid", errorsFrom(response).get("email"));
    }

    // Verifies missing-record exceptions return HTTP 404 with their message.
    @Test
    void missingAddressBookReturnsNotFoundResponse() {
        ResponseEntity<Map<String, String>> response = handler.handleAddressBookNotFound(
                new AddressBookException("Address Book record with id 77 was not found"));
        assertEquals(404, response.getStatusCode().value());
        assertEquals("Address Book record with id 77 was not found",
                response.getBody().get("message"));
    }

    // Builds the binding result containing the supplied field errors.
    private BeanPropertyBindingResult bindingResult(FieldError... errors) {
        BeanPropertyBindingResult result = new BeanPropertyBindingResult(new AddressBookDTO(), "dto");
        for (FieldError error : errors) {
            result.addError(error);
        }
        return result;
    }

    // Builds a validation exception for the create endpoint parameter.
    private MethodArgumentNotValidException invalidRequest(
            BeanPropertyBindingResult bindingResult) throws Exception {
        MethodParameter parameter = new MethodParameter(
                AddressBookController.class.getMethod("createAddressBook", AddressBookDTO.class), 0);
        return new MethodArgumentNotValidException(parameter, bindingResult);
    }

    // Extracts the structured field-error map from a response.
    @SuppressWarnings("unchecked")
    private Map<String, String> errorsFrom(ResponseEntity<Map<String, Object>> response) {
        return (Map<String, String>) response.getBody().get("errors");
    }
}
