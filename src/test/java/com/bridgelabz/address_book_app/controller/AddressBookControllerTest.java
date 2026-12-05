package com.bridgelabz.address_book_app.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests the sample address book REST controller endpoints.
 * Checks response messages, status codes, and request data handling.
 */
class AddressBookControllerTest {

    private AddressBookController controller;

    // Creates a controller instance before each endpoint test.
    @BeforeEach
    void setUp() {
        controller = new AddressBookController();
    }

    // Verifies the collection endpoint returns a successful response message.
    @Test
    void getAllAddressBooksReturnsSuccess() {
        ResponseEntity<Map<String, String>> response = controller.getAllAddressBooks();
        assertEquals(200, response.getStatusCode().value());
        assertEquals("GET request successful", response.getBody().get("message"));
    }

    // Verifies the ID endpoint returns the requested ID and message.
    @Test
    void getAddressBookByIdReturnsRequestedId() {
        ResponseEntity<Map<String, Object>> response = controller.getAddressBookById(7);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(7, response.getBody().get("id"));
        assertEquals("GET by ID request successful", response.getBody().get("message"));
    }

    // Verifies POST returns HTTP 201 and preserves the supplied request data.
    @Test
    void createAddressBookReturnsCreatedResponse() {
        Map<String, Object> request = Map.of("name", "Ada Lovelace");
        ResponseEntity<Map<String, Object>> response = controller.createAddressBook(request);
        assertEquals(201, response.getStatusCode().value());
        assertEquals(request, response.getBody().get("data"));
    }

    // Verifies PUT returns the ID and updated request data.
    @Test
    void updateAddressBookReturnsUpdatedData() {
        Map<String, Object> request = Map.of("name", "Ada Byron");
        ResponseEntity<Map<String, Object>> response = controller.updateAddressBook(7, request);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(7, response.getBody().get("id"));
        assertEquals(request, response.getBody().get("updatedData"));
    }

    // Verifies DELETE returns the requested ID and success message.
    @Test
    void deleteAddressBookReturnsRequestedId() {
        ResponseEntity<Map<String, Object>> response = controller.deleteAddressBook(7);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(7, response.getBody().get("id"));
        assertEquals("DELETE request successful", response.getBody().get("message"));
    }

    // Verifies the controller instance can be created.
    @Test
    void controllerIsCreatedBeforeEndpointCalls() {
        assertNotNull(controller);
    }
}
