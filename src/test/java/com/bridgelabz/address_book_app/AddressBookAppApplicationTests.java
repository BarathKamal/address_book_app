package com.bridgelabz.address_book_app;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import com.bridgelabz.address_book_app.service.AddressBookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests startup, server configuration, and service-layer address book operations. */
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

    // Verifies the service returns its current address book record.
    @Test
    void getAllAddressBooksReturnsSeedRecord() {
        List<AddressBookModel> records = new AddressBookService().getAllAddressBooks();

        assertEquals(1, records.size());
        assertEquals(1, records.get(0).getId());
        assertEquals("Dhoni", records.get(0).getName());
    }

    // Verifies ID lookup uses the requested ID.
    @Test
    void getAddressBookByIdUsesRequestedId() {
        AddressBookModel record = new AddressBookService().getAddressBookById(17);

        assertEquals(17, record.getId());
        assertEquals("Dhoni", record.getName());
    }

    // Verifies creation maps the DTO name to a new model.
    @Test
    void createAddressBookUsesDtoName() {
        AddressBookModel record =
                new AddressBookService().createAddressBook(new AddressBookDTO("Ada Lovelace"));

        assertEquals(1, record.getId());
        assertEquals("Ada Lovelace", record.getName());
    }

    // Verifies update maps the ID and DTO name to the model.
    @Test
    void updateAddressBookUsesIdAndDtoName() {
        AddressBookModel record =
                new AddressBookService().updateAddressBook(6, new AddressBookDTO("Ada Byron"));

        assertEquals(6, record.getId());
        assertEquals("Ada Byron", record.getName());
    }

    // Verifies deletion returns its success message.
    @Test
    void deleteAddressBookReturnsSuccessMessage() {
        String response = new AddressBookService().deleteAddressBook(6);

        assertEquals("Address Book record deleted successfully: 6", response);
    }
}
