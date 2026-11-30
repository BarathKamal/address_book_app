package com.bridgelabz.address_book_app;

import com.bridgelabz.address_book_app.controller.AddressBookController;
import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.exception.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.MethodParameter;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests startup and structured validation error responses. */
@SpringBootTest
class AddressBookAppApplicationTests {

    @Value("${server.port}")
    private int serverPort;

    // Verifies the Spring application context loads successfully.
    @Test
    void contextLoads() {
    }

    // Verifies the application server uses port 8085.
    @Test
    void serverUsesPort8085() {
        assertEquals(8085, serverPort);
    }

    // Verifies validation errors return HTTP 400 and prefer required-field messages.
    @Test
    void validationHandlerReturnsRequiredFieldMessage() throws Exception {
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new AddressBookDTO(), "addressBookDTO");
        bindingResult.addError(new FieldError("addressBookDTO", "name", null, false,
                new String[]{"Pattern"}, null, "Name must contain letters"));
        bindingResult.addError(new FieldError("addressBookDTO", "name", null, false,
                new String[]{"NotBlank"}, null, "Name is required"));
        MethodArgumentNotValidException exception = invalidRequest(bindingResult);

        ResponseEntity<Map<String, Object>> response =
                new GlobalExceptionHandler().handleValidationErrors(exception);

        assertEquals(400, response.getStatusCode().value());
        assertEquals("Request validation failed", response.getBody().get("message"));
        assertEquals("Name is required", errorsFrom(response).get("name"));
    }

    // Verifies a missing validation message receives the fallback text.
    @Test
    void validationHandlerUsesFallbackForMissingMessage() throws Exception {
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new AddressBookDTO(), "addressBookDTO");
        bindingResult.addError(new FieldError("addressBookDTO", "name", null, false,
                null, null, null));
        MethodArgumentNotValidException exception = invalidRequest(bindingResult);

        ResponseEntity<Map<String, Object>> response =
                new GlobalExceptionHandler().handleValidationErrors(exception);

        assertEquals(400, response.getStatusCode().value());
        assertEquals("Invalid value", errorsFrom(response).get("name"));
    }

    // Builds the validation exception for the create endpoint's DTO parameter.
    private MethodArgumentNotValidException invalidRequest(
            BeanPropertyBindingResult bindingResult) throws Exception {
        MethodParameter parameter = new MethodParameter(
                AddressBookController.class.getMethod(
                        "createAddressBook", AddressBookDTO.class),
                0);
        return new MethodArgumentNotValidException(parameter, bindingResult);
    }

    // Extracts the field-error map from the validation response.
    @SuppressWarnings("unchecked")
    private Map<String, String> errorsFrom(ResponseEntity<Map<String, Object>> response) {
        return (Map<String, String>) response.getBody().get("errors");
    }
}
