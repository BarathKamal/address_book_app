package com.bridgelabz.address_book_app;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import com.bridgelabz.address_book_app.service.AddressBookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Tests startup and the in-memory address book CRUD behavior. */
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

    // Verifies created records receive increasing IDs and are stored.
    @Test
    void createAddressBooksStoresRecordsWithIncreasingIds() {
        AddressBookService service = new AddressBookService();

        AddressBookModel first = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));
        AddressBookModel second = service.createAddressBook(new AddressBookDTO("Grace Hopper"));

        assertEquals(1, first.getId());
        assertEquals(2, second.getId());
        assertEquals(2, service.getAllAddressBooks().size());
    }

    // Verifies stored records can be listed and retrieved by ID.
    @Test
    void getAddressBookReturnsStoredRecord() {
        AddressBookService service = new AddressBookService();
        AddressBookModel created = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));

        List<AddressBookModel> records = service.getAllAddressBooks();
        AddressBookModel found = service.getAddressBookById(created.getId());

        assertEquals(1, records.size());
        assertEquals("Ada Lovelace", found.getName());
    }

    // Verifies a missing ID returns null in this implementation stage.
    @Test
    void getAddressBookReturnsNullForMissingId() {
        assertNull(new AddressBookService().getAddressBookById(99));
    }

    // Verifies an existing record is updated and a missing ID returns null.
    @Test
    void updateAddressBookChangesStoredName() {
        AddressBookService service = new AddressBookService();
        AddressBookModel created = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));

        AddressBookModel updated =
                service.updateAddressBook(created.getId(), new AddressBookDTO("Ada Byron"));

        assertEquals("Ada Byron", updated.getName());
        assertNull(service.updateAddressBook(99, new AddressBookDTO("Missing")));
    }

    // Verifies delete removes an existing record and reports a missing ID.
    @Test
    void deleteAddressBookRemovesStoredRecord() {
        AddressBookService service = new AddressBookService();
        AddressBookModel created = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));

        assertEquals("Address Book record deleted successfully",
                service.deleteAddressBook(created.getId()));
        assertEquals(0, service.getAllAddressBooks().size());
        assertEquals("Address Book record not found", service.deleteAddressBook(99));
    }
}
