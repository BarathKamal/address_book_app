package com.bridgelabz.address_book_app.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Tests the address book request data transfer object.
 * Checks its constructors and name getter and setter behavior.
 */
class AddressBookDTOTest {

    // Verifies the no-argument constructor leaves the name unset.
    @Test
    void emptyConstructorLeavesNameNull() {
        assertNull(new AddressBookDTO().getName());
    }

    // Verifies the name constructor stores the supplied value.
    @Test
    void nameConstructorStoresName() {
        assertEquals("Ada Lovelace", new AddressBookDTO("Ada Lovelace").getName());
    }

    // Verifies the setter replaces the existing name.
    @Test
    void setterReplacesName() {
        AddressBookDTO dto = new AddressBookDTO("Ada Lovelace");
        dto.setName("Ada Byron");
        assertEquals("Ada Byron", dto.getName());
    }

    // Verifies the setter can assign a name after empty construction.
    @Test
    void setterAssignsNameToEmptyDto() {
        AddressBookDTO dto = new AddressBookDTO();
        dto.setName("Grace Hopper");
        assertEquals("Grace Hopper", dto.getName());
    }

    // Verifies separate DTO instances retain their own name values.
    @Test
    void dtoInstancesKeepIndependentNames() {
        AddressBookDTO first = new AddressBookDTO("Ada");
        AddressBookDTO second = new AddressBookDTO("Grace");
        assertEquals("Ada", first.getName());
        assertEquals("Grace", second.getName());
    }
}
