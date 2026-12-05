package com.bridgelabz.address_book_app.dto;

import org.junit.jupiter.api.Test;
import lombok.Getter;
import lombok.Setter;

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

    // Verifies separate DTO instances keep independent values.
    @Test
    void dtoInstancesKeepIndependentNames() {
        AddressBookDTO first = new AddressBookDTO("Ada");
        AddressBookDTO second = new AddressBookDTO("Grace");
        assertEquals("Ada", first.getName());
        assertEquals("Grace", second.getName());
    }

    // Verifies Lombok generates getter and setter accessors for the DTO.
    @Test
    void dtoDeclaresLombokAccessors() {
        assertTrue(AddressBookDTO.class.isAnnotationPresent(Getter.class));
        assertTrue(AddressBookDTO.class.isAnnotationPresent(Setter.class));
    }
}
