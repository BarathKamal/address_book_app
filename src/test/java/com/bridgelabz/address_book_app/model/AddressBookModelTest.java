package com.bridgelabz.address_book_app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    // Verifies the model is mapped as the address book entity and table.
    @Test
    void modelMapsToAddressBookEntityTable() {
        assertTrue(AddressBookModel.class.isAnnotationPresent(Entity.class));
        assertEquals("address_book", AddressBookModel.class.getAnnotation(Table.class).name());
    }

    // Verifies the entity ID uses database-generated identity values.
    @Test
    void idUsesIdentityGeneration() throws NoSuchFieldException {
        Field idField = AddressBookModel.class.getDeclaredField("id");
        assertTrue(idField.isAnnotationPresent(Id.class));
        assertEquals(GenerationType.IDENTITY,
                idField.getAnnotation(GeneratedValue.class).strategy());
    }
}
