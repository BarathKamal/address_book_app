package com.bridgelabz.address_book_app.controller;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.exception.AddressBookException;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import com.bridgelabz.address_book_app.service.AddressBookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests controller responses for address book requests.
 * Checks each CRUD endpoint delegates to the service layer correctly.
 */
class AddressBookControllerTest {

    private AddressBookController controller;

    // Creates a controller with a fresh in-memory service for every test.
    @BeforeEach
    void setUp() {
        controller = new AddressBookController();
        ReflectionTestUtils.setField(controller, "addressBookService", new AddressBookService());
    }

    // Verifies the collection endpoint returns an empty list before records are added.
    @Test
    void getAllAddressBooksStartsEmpty() {
        ResponseEntity<List<AddressBookModel>> response = controller.getAllAddressBooks();
        assertEquals(200, response.getStatusCode().value());
        assertEquals(0, response.getBody().size());
    }

    // Verifies the ID endpoint propagates a missing-record exception.
    @Test
    void getAddressBookByIdThrowsWhenMissing() {
        AddressBookException exception = assertThrows(AddressBookException.class,
                () -> controller.getAddressBookById(7));
        assertEquals("Address Book record with id 7 was not found", exception.getMessage());
    }

    // Verifies POST returns HTTP 201 with the submitted DTO name.
    @Test
    void createAddressBookReturnsCreatedRecord() {
        ResponseEntity<AddressBookModel> response =
                controller.createAddressBook(new AddressBookDTO("Ada Lovelace"));
        assertEquals(201, response.getStatusCode().value());
        assertEquals("Ada Lovelace", response.getBody().getName());
    }

    // Verifies PUT updates an existing record and returns its new name.
    @Test
    void updateAddressBookReturnsUpdatedRecord() {
        controller.createAddressBook(new AddressBookDTO("Ada Lovelace"));
        ResponseEntity<AddressBookModel> response =
                controller.updateAddressBook(1, new AddressBookDTO("Ada Byron"));
        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().getId());
        assertEquals("Ada Byron", response.getBody().getName());
    }

    // Verifies DELETE removes an existing record and returns a success message.
    @Test
    void deleteAddressBookReturnsSuccessMessage() {
        controller.createAddressBook(new AddressBookDTO("Ada Lovelace"));
        ResponseEntity<String> response = controller.deleteAddressBook(1);
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Address Book record deleted successfully", response.getBody());
    }

    // Verifies POSTed records are available through the collection endpoint.
    @Test
    void createdRecordAppearsInCollection() {
        controller.createAddressBook(new AddressBookDTO("Ada Lovelace"));
        ResponseEntity<List<AddressBookModel>> response = controller.getAllAddressBooks();
        assertEquals(1, response.getBody().size());
        assertEquals("Ada Lovelace", response.getBody().get(0).getName());
    }
}
