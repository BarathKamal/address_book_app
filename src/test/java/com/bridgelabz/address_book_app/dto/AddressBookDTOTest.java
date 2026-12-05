package com.bridgelabz.address_book_app.dto;

import org.junit.jupiter.api.Test;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.Validation;
import jakarta.validation.Validator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the address book request data transfer object.
 * Checks its constructors and name getter and setter behavior.
 */
class AddressBookDTOTest {

    // Verifies empty construction leaves the name unset.
    @Test
    void emptyConstructorLeavesNameNull() {
        assertNull(new AddressBookDTO().getName());
    }

    // Verifies the name constructor stores its supplied value.
    @Test
    void nameConstructorStoresName() {
        assertEquals("Ada Lovelace", new AddressBookDTO("Ada Lovelace").getName());
    }

    // Verifies the setter replaces an existing name.
    @Test
    void setterReplacesName() {
        AddressBookDTO dto = new AddressBookDTO("Ada");
        dto.setName("Ada Byron");
        assertEquals("Ada Byron", dto.getName());
    }

    // Verifies the setter assigns a name after empty construction.
    @Test
    void setterAssignsNameToEmptyDto() {
        AddressBookDTO dto = new AddressBookDTO();
        dto.setName("Grace Hopper");
        assertEquals("Grace Hopper", dto.getName());
    }

    // Verifies supported name formats pass bean validation.
    @Test
    void validationAcceptsSupportedNameFormats() {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        assertTrue(validator.validate(new AddressBookDTO("Ada Lovelace")).isEmpty());
        assertTrue(validator.validate(new AddressBookDTO("O'Connor")).isEmpty());
        assertTrue(validator.validate(new AddressBookDTO("Jean-Luc")).isEmpty());
    }

    // Verifies blank and malformed names fail bean validation.
    @Test
    void validationRejectsBlankAndMalformedNames() {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        assertTrue(validator.validate(new AddressBookDTO(" ")).stream()
                .anyMatch(error -> error.getMessage().equals("Name is required")));
        assertTrue(validator.validate(new AddressBookDTO("Ada123")).stream()
                .anyMatch(error -> error.getMessage().startsWith("Name must contain letters")));
    }

    // Verifies Lombok generates getter and setter accessors for the DTO.
    @Test
    void dtoDeclaresLombokAccessors() {
        assertTrue(AddressBookDTO.class.isAnnotationPresent(Getter.class));
        assertTrue(AddressBookDTO.class.isAnnotationPresent(Setter.class));
    }
}
