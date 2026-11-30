package com.bridgelabz.address_book_app;

import com.bridgelabz.address_book_app.controller.AddressBookController;
import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Tests application startup and the DTO and model functionality. */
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

    // Verifies the DTO constructor and accessors preserve the supplied name.
    @Test
    void dtoStoresName() {
        AddressBookDTO dto = new AddressBookDTO("Ada Lovelace");

        assertEquals("Ada Lovelace", dto.getName());
        dto.setName("Ada Byron");
        assertEquals("Ada Byron", dto.getName());
    }

    // Verifies an empty DTO starts without a name.
    @Test
    void emptyDtoHasNoName() {
        assertNull(new AddressBookDTO().getName());
    }

    // Verifies the model constructor and accessors preserve both fields.
    @Test
    void modelStoresIdAndName() {
        AddressBookModel model = new AddressBookModel(8, "Ada Lovelace");

        assertEquals(8, model.getId());
        assertEquals("Ada Lovelace", model.getName());
        model.setId(9);
        model.setName("Ada Byron");
        assertEquals(9, model.getId());
        assertEquals("Ada Byron", model.getName());
    }

    // Verifies the empty model can be populated with its setters.
    @Test
    void emptyModelCanBePopulated() {
        AddressBookModel model = new AddressBookModel();

        model.setId(1);
        model.setName("Grace Hopper");

        assertEquals(1, model.getId());
        assertEquals("Grace Hopper", model.getName());
    }

    // Verifies the controller converts the request DTO into a response model.
    @Test
    void controllerCreatesModelFromDto() {
        AddressBookController controller = new AddressBookController();

        ResponseEntity<AddressBookModel> response =
                controller.createAddressBook(new AddressBookDTO("Ada Lovelace"));

        assertEquals(201, response.getStatusCode().value());
        assertEquals(1, response.getBody().getId());
        assertEquals("Ada Lovelace", response.getBody().getName());
    }
}
