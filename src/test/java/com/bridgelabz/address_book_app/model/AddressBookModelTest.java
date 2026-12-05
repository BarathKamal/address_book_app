package com.bridgelabz.address_book_app.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Tests the address book record model.
 * Checks its constructors and ID and name accessor behavior.
 */
class AddressBookModelTest {

    // Verifies the no-argument constructor initializes the default values.
    @Test
    void emptyConstructorInitializesDefaultValues() {
        AddressBookModel model = new AddressBookModel();
        assertEquals(0, model.getId());
        assertNull(model.getName());
    }

    // Verifies the full constructor stores both record fields.
    @Test
    void fullConstructorStoresIdAndName() {
        AddressBookModel model = new AddressBookModel(8, "Ada Lovelace");
        assertEquals(8, model.getId());
        assertEquals("Ada Lovelace", model.getName());
    }

    // Verifies the ID setter updates the record ID.
    @Test
    void idSetterUpdatesId() {
        AddressBookModel model = new AddressBookModel(1, "Ada");
        model.setId(9);
        assertEquals(9, model.getId());
    }

    // Verifies the name setter updates the record name.
    @Test
    void nameSetterUpdatesName() {
        AddressBookModel model = new AddressBookModel(1, "Ada");
        model.setName("Grace Hopper");
        assertEquals("Grace Hopper", model.getName());
    }

    // Verifies changing one model does not change another model's fields.
    @Test
    void modelInstancesKeepIndependentFields() {
        AddressBookModel first = new AddressBookModel(1, "Ada");
        AddressBookModel second = new AddressBookModel(2, "Grace");
        first.setName("Augusta Ada");
        assertEquals("Augusta Ada", first.getName());
        assertEquals("Grace", second.getName());
    }
}
