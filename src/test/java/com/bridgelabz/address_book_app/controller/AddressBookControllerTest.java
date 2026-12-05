package com.bridgelabz.address_book_app.controller;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests controller responses for address book requests.
 * Checks each CRUD endpoint delegates to the service layer correctly.
 */
@SpringBootTest
class AddressBookControllerTest {

    @Autowired
    private AddressBookController controller;

    // Verifies the collection endpoint returns the service records.
    @Test
    void getAllAddressBooksReturnsRecords() {
        ResponseEntity<List<AddressBookModel>> response = controller.getAllAddressBooks();
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Dhoni", response.getBody().get(0).getName());
    }

    // Verifies the ID endpoint preserves the requested ID.
    @Test
    void getAddressBookByIdReturnsRequestedId() {
        ResponseEntity<AddressBookModel> response = controller.getAddressBookById(7);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(7, response.getBody().getId());
    }

    // Verifies POST returns HTTP 201 with the submitted DTO name.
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

    // Verifies DELETE returns the service success message.
    @Test
    void deleteAddressBookReturnsSuccessMessage() {
        ResponseEntity<String> response = controller.deleteAddressBook(9);
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Address Book record deleted successfully: 9", response.getBody());
    }
}
