package com.bridgelabz.address_book_app.controller;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the sample address book controller endpoints.
 * Checks response codes and record data for each CRUD operation.
 */
class AddressBookControllerTest {

    private AddressBookController controller;

    // Creates a controller instance before each endpoint test.
    @BeforeEach
    void setUp() {
        controller = new AddressBookController();
    }

    // Verifies the collection endpoint returns the sample address book record.
    @Test
    void getAllAddressBooksReturnsSampleRecord() {
        ResponseEntity<List<AddressBookModel>> response = controller.getAllAddressBooks();
        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());
        assertEquals("Dhoni", response.getBody().get(0).getName());
    }

    // Verifies the ID endpoint returns the requested record ID.
    @Test
    void getAddressBookByIdReturnsRequestedId() {
        ResponseEntity<AddressBookModel> response = controller.getAddressBookById(7);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(7, response.getBody().getId());
        assertEquals("Barath", response.getBody().getName());
    }

    // Verifies POST returns HTTP 201 and uses the DTO name.
    @Test
    void createAddressBookReturnsCreatedRecord() {
        ResponseEntity<AddressBookModel> response =
                controller.createAddressBook(new AddressBookDTO("Ada Lovelace"));
        assertEquals(201, response.getStatusCode().value());
        assertEquals("Ada Lovelace", response.getBody().getName());
    }

    // Verifies PUT returns the requested ID and updated name.
    @Test
    void updateAddressBookReturnsUpdatedRecord() {
        ResponseEntity<AddressBookModel> response =
                controller.updateAddressBook(8, new AddressBookDTO("Ada Byron"));
        assertEquals(200, response.getStatusCode().value());
        assertEquals(8, response.getBody().getId());
        assertEquals("Ada Byron", response.getBody().getName());
    }

    // Verifies DELETE returns a successful status and record-specific message.
    @Test
    void deleteAddressBookReturnsSuccessMessage() {
        ResponseEntity<String> response = controller.deleteAddressBook(9);
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Address Book record deleted successfully: 9", response.getBody());
    }

    // Verifies separate controller instances can serve requests independently.
    @Test
    void controllerCreatesIndependentResponses() {
        ResponseEntity<AddressBookModel> first = controller.getAddressBookById(3);
        ResponseEntity<AddressBookModel> second = controller.getAddressBookById(4);
        assertEquals(3, first.getBody().getId());
        assertEquals(4, second.getBody().getId());
    }
}
