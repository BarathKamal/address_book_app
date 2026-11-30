package com.bridgelabz.address_book_app;

import com.bridgelabz.address_book_app.controller.AddressBookController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests application startup, configured port, and REST controller behavior. */
@SpringBootTest
class AddressBookAppApplicationTests {

    private AddressBookController controller;

    @Value("${server.port}")
    private int serverPort;

    // Creates a fresh controller instance before each endpoint test.
    @BeforeEach
    void setUp() {
        controller = new AddressBookController();
    }

    // Verifies the Spring application context loads successfully.
    @Test
    void contextLoads() {
    }

    // Verifies the application server uses port 8085.
    @Test
    void serverUsesPort8085() {
        assertEquals(8085, serverPort);
    }

    // Verifies the collection endpoint response.
    @Test
    void getAllAddressBooksReturnsSuccess() {
        ResponseEntity<Map<String, String>> response = controller.getAllAddressBooks();

        assertEquals(200, response.getStatusCode().value());
        assertEquals("GET request successful", response.getBody().get("message"));
    }

    // Verifies the ID endpoint returns the requested ID.
    @Test
    void getAddressBookByIdReturnsRequestedId() {
        ResponseEntity<Map<String, Object>> response = controller.getAddressBookById(7);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(7, response.getBody().get("id"));
    }

    // Verifies POST returns the supplied request data with HTTP 201.
    @Test
    void createAddressBookReturnsCreatedResponse() {
        Map<String, Object> request = Map.of("name", "Ada Lovelace");

        ResponseEntity<Map<String, Object>> response = controller.createAddressBook(request);

        assertEquals(201, response.getStatusCode().value());
        assertEquals(request, response.getBody().get("data"));
    }

    // Verifies PUT returns the requested ID and updated data.
    @Test
    void updateAddressBookReturnsUpdatedData() {
        Map<String, Object> request = Map.of("name", "Ada Byron");

        ResponseEntity<Map<String, Object>> response = controller.updateAddressBook(7, request);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(7, response.getBody().get("id"));
        assertEquals(request, response.getBody().get("updatedData"));
    }

    // Verifies DELETE returns the requested record ID.
    @Test
    void deleteAddressBookReturnsRequestedId() {
        ResponseEntity<Map<String, Object>> response = controller.deleteAddressBook(7);

        assertEquals(200, response.getStatusCode().value());
        assertEquals(7, response.getBody().get("id"));
    }
}
