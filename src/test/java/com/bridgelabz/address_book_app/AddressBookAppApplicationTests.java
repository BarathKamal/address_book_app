package com.bridgelabz.address_book_app;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import com.bridgelabz.address_book_app.service.AddressBookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests startup and Lombok-generated DTO accessors in service operations. */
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

    // Verifies Lombok-generated DTO getter and setter methods.
    @Test
    void dtoGeneratedAccessorsPreserveName() {
        AddressBookDTO dto = new AddressBookDTO();

        dto.setName("Ada Lovelace");

        assertEquals("Ada Lovelace", dto.getName());
    }

    // Verifies the DTO constructor initializes the Lombok-managed property.
    @Test
    void dtoConstructorInitializesName() {
        AddressBookDTO dto = new AddressBookDTO("Grace Hopper");

        assertEquals("Grace Hopper", dto.getName());
    }

    // Verifies service creation reads the name through the generated getter.
    @Test
    void serviceCreatesModelFromDtoName() {
        AddressBookModel record =
                new AddressBookService().createAddressBook(new AddressBookDTO("Ada Lovelace"));

        assertEquals("Ada Lovelace", record.getName());
    }

    // Verifies service update uses generated DTO accessors.
    @Test
    void serviceUpdatesModelNameFromDto() {
        AddressBookService service = new AddressBookService();
        AddressBookModel created = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));

        AddressBookModel updated =
                service.updateAddressBook(created.getId(), new AddressBookDTO("Ada Byron"));

        assertEquals("Ada Byron", updated.getName());
    }
}
