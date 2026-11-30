package com.bridgelabz.address_book_app;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.exception.AddressBookException;
import com.bridgelabz.address_book_app.exception.GlobalExceptionHandler;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import com.bridgelabz.address_book_app.service.AddressBookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests startup and missing-ID service and error-handler behavior. */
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

    // Verifies lookup of an unknown ID throws the custom exception.
    @Test
    void getMissingAddressBookThrowsException() {
        AddressBookException exception = assertThrows(AddressBookException.class,
                () -> new AddressBookService().getAddressBookById(42));

        assertEquals("Address Book record with id 42 was not found", exception.getMessage());
    }

    // Verifies update of an unknown ID throws the custom exception.
    @Test
    void updateMissingAddressBookThrowsException() {
        assertThrows(AddressBookException.class,
                () -> new AddressBookService().updateAddressBook(42, new AddressBookDTO("Ada")));
    }

    // Verifies deletion of an unknown ID throws the custom exception.
    @Test
    void deleteMissingAddressBookThrowsException() {
        assertThrows(AddressBookException.class,
                () -> new AddressBookService().deleteAddressBook(42));
    }

    // Verifies the global handler maps the missing-record error to HTTP 404.
    @Test
    void missingAddressBookHandlerReturnsNotFound() {
        String message = "Address Book record with id 42 was not found";
        ResponseEntity<Map<String, String>> response =
                new GlobalExceptionHandler().handleAddressBookNotFound(
                        new AddressBookException(message));

        assertEquals(404, response.getStatusCode().value());
        assertEquals(message, response.getBody().get("message"));
    }

    // Verifies normal create, retrieve, update, and delete operations still work.
    @Test
    void existingAddressBookSupportsCrudOperations() {
        AddressBookService service = new AddressBookService();
        AddressBookModel created = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));

        assertEquals("Ada Lovelace", service.getAddressBookById(created.getId()).getName());
        assertEquals("Ada Byron",
                service.updateAddressBook(created.getId(), new AddressBookDTO("Ada Byron")).getName());
        assertEquals("Address Book record deleted successfully",
                service.deleteAddressBook(created.getId()));
    }
}
