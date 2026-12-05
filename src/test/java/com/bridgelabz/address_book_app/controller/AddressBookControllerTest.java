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
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests the address book REST controller endpoints.
 * Checks response statuses and service results without a database connection.
 */
class AddressBookControllerTest {

    private AddressBookController controller;
    private AddressBookService service;

    // Creates a controller with a mocked service before each endpoint test.
    @BeforeEach
    void setUp() {
        controller = new AddressBookController();
        service = mock(AddressBookService.class);
        ReflectionTestUtils.setField(controller, "addressBookService", service);
    }

    // Verifies the collection endpoint returns service records.
    @Test
    void getAllAddressBooksReturnsRecords() {
        List<AddressBookModel> records = List.of(new AddressBookModel(1, "Ada"));
        when(service.getAllAddressBooks()).thenReturn(records);
        ResponseEntity<List<AddressBookModel>> response = controller.getAllAddressBooks();
        assertEquals(200, response.getStatusCode().value());
        assertEquals(records, response.getBody());
    }

    // Verifies the ID endpoint returns the requested record.
    @Test
    void getAddressBookByIdReturnsRecord() {
        AddressBookModel record = new AddressBookModel(7, "Ada");
        when(service.getAddressBookById(7)).thenReturn(record);
        ResponseEntity<AddressBookModel> response = controller.getAddressBookById(7);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(record, response.getBody());
    }

    // Verifies the ID endpoint propagates a missing-record exception.
    @Test
    void getAddressBookByIdPropagatesMissingRecord() {
        when(service.getAddressBookById(77))
                .thenThrow(new AddressBookException("Address Book record with id 77 was not found"));
        assertThrows(AddressBookException.class, () -> controller.getAddressBookById(77));
    }

    // Verifies POST returns HTTP 201 and the service-created record.
    @Test
    void createAddressBookReturnsCreatedRecord() {
        AddressBookDTO dto = new AddressBookDTO("Ada Lovelace");
        AddressBookModel record = new AddressBookModel(1, "Ada Lovelace");
        when(service.createAddressBook(dto)).thenReturn(record);
        ResponseEntity<AddressBookModel> response = controller.createAddressBook(dto);
        assertEquals(201, response.getStatusCode().value());
        assertEquals(record, response.getBody());
    }

    // Verifies PUT returns the service-updated record.
    @Test
    void updateAddressBookReturnsUpdatedRecord() {
        AddressBookDTO dto = new AddressBookDTO("Ada Byron");
        AddressBookModel record = new AddressBookModel(8, "Ada Byron");
        when(service.updateAddressBook(8, dto)).thenReturn(record);
        ResponseEntity<AddressBookModel> response = controller.updateAddressBook(8, dto);
        assertEquals(200, response.getStatusCode().value());
        assertEquals(record, response.getBody());
    }

    // Verifies DELETE returns the service success message.
    @Test
    void deleteAddressBookReturnsSuccessMessage() {
        when(service.deleteAddressBook(9)).thenReturn("Address Book record deleted successfully");
        ResponseEntity<String> response = controller.deleteAddressBook(9);
        assertEquals(200, response.getStatusCode().value());
        assertEquals("Address Book record deleted successfully", response.getBody());
    }
}
