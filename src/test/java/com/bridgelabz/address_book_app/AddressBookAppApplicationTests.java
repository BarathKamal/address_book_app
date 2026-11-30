package com.bridgelabz.address_book_app;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests startup and address book name validation constraints. */
@SpringBootTest
class AddressBookAppApplicationTests {

    @Autowired
    private Validator validator;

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

    // Verifies blank names fail the required-field constraint.
    @Test
    void blankNameIsRejected() {
        Set<ConstraintViolation<AddressBookDTO>> violations =
                validator.validate(new AddressBookDTO("  "));

        assertTrue(violations.stream()
                .anyMatch(violation -> violation.getMessage().equals("Name is required")));
    }

    // Verifies names with allowed spaces, apostrophes, and hyphens pass.
    @Test
    void supportedNameFormatsAreAccepted() {
        assertTrue(validator.validate(new AddressBookDTO("Ada Lovelace")).isEmpty());
        assertTrue(validator.validate(new AddressBookDTO("O'Connor")).isEmpty());
        assertTrue(validator.validate(new AddressBookDTO("Jean-Luc")).isEmpty());
    }

    // Verifies digits and punctuation outside the supported format are rejected.
    @Test
    void unsupportedCharactersAreRejected() {
        Set<ConstraintViolation<AddressBookDTO>> violations =
                validator.validate(new AddressBookDTO("Ada123"));

        assertTrue(violations.stream()
                .anyMatch(violation -> violation.getMessage().startsWith("Name must contain letters")));
    }
}
