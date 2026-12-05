package com.bridgelabz.address_book_app.repository;

import com.bridgelabz.address_book_app.model.AddressBookModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests address book repository operations against an embedded database.
 * Checks record persistence and the inherited Spring Data CRUD methods.
 */
@DataJpaTest
class AddressBookRepositoryTest {

    @Autowired
    private AddressBookRepository repository;

    // Verifies repository save assigns an ID and persists the name.
    @Test
    void savePersistsAddressBookRecord() {
        AddressBookModel saved = repository.save(new AddressBookModel(0, "Ada Lovelace"));
        assertTrue(saved.getId() > 0);
        assertEquals("Ada Lovelace", saved.getName());
    }

    // Verifies a saved record can be retrieved by its generated ID.
    @Test
    void findByIdReturnsSavedRecord() {
        AddressBookModel saved = repository.save(new AddressBookModel(0, "Ada"));
        Optional<AddressBookModel> found = repository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Ada", found.get().getName());
    }

    // Verifies findAll returns every stored address book record.
    @Test
    void findAllReturnsStoredRecords() {
        repository.save(new AddressBookModel(0, "Ada"));
        repository.save(new AddressBookModel(0, "Grace"));
        List<AddressBookModel> records = repository.findAll();
        assertEquals(2, records.size());
    }

    // Verifies updating a saved record persists its changed name.
    @Test
    void saveUpdatesExistingRecord() {
        AddressBookModel saved = repository.save(new AddressBookModel(0, "Ada"));
        saved.setName("Ada Byron");
        repository.save(saved);
        assertEquals("Ada Byron", repository.findById(saved.getId()).orElseThrow().getName());
    }

    // Verifies delete removes a saved record from the repository.
    @Test
    void deleteRemovesSavedRecord() {
        AddressBookModel saved = repository.save(new AddressBookModel(0, "Ada"));
        repository.delete(saved);
        assertFalse(repository.findById(saved.getId()).isPresent());
    }

    // Verifies count reflects the number of persisted records.
    @Test
    void countReturnsNumberOfSavedRecords() {
        repository.save(new AddressBookModel(0, "Ada"));
        repository.save(new AddressBookModel(0, "Grace"));
        assertEquals(2, repository.count());
    }
}
