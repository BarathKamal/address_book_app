package com.bridgelabz.address_book_app.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Tests the address book record model.
 * Checks its constructors and ID and name accessor behavior.
 */
class AddressBookModelTest {

    // Verifies empty construction initializes default values.
    @Test
    void emptyConstructorInitializesDefaults() {
        AddressBookModel model = new AddressBookModel();
        assertEquals(0, model.getId());
        assertNull(model.getName());
    }

    // Verifies the full constructor stores ID and name.
    @Test
    void fullConstructorStoresFields() {
        AddressBookModel model = new AddressBookModel(8, "Ada Lovelace");
        assertEquals(8, model.getId());
        assertEquals("Ada Lovelace", model.getName());
    }

    // Verifies the ID setter changes the model ID.
    @Test
    void idSetterUpdatesId() {
        AddressBookModel model = new AddressBookModel(1, "Ada");
        model.setId(9);
        assertEquals(9, model.getId());
    }

    // Verifies the name setter changes the model name.
    @Test
    void nameSetterUpdatesName() {
        AddressBookModel model = new AddressBookModel(1, "Ada");
        model.setName("Grace Hopper");
        assertEquals("Grace Hopper", model.getName());
    }

    // Verifies model instances retain independent values.
    @Test
    void modelInstancesKeepIndependentNames() {
        AddressBookModel first = new AddressBookModel(1, "Ada");
        AddressBookModel second = new AddressBookModel(2, "Grace");
        first.setName("Augusta Ada");
        assertEquals("Augusta Ada", first.getName());
        assertEquals("Grace", second.getName());
    }
}
