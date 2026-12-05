package com.bridgelabz.address_book_app.service;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.exception.AddressBookException;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import com.bridgelabz.address_book_app.repository.AddressBookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests service operations backed by the address book repository.
 * Checks CRUD delegation, saved data, and missing-record behavior.
 */
class AddressBookServiceTest {

    private AddressBookRepository repository;
    private AddressBookService service;

    // Creates a service with a mocked repository before each test.
    @BeforeEach
    void setUp() {
        repository = mock(AddressBookRepository.class);
        service = new AddressBookService(repository);
    }

    // Verifies listing delegates to the repository.
    @Test
    void getAllAddressBooksReturnsRepositoryRecords() {
        List<AddressBookModel> records = List.of(new AddressBookModel(1, "Ada"));
        when(repository.findAll()).thenReturn(records);
        assertEquals(records, service.getAllAddressBooks());
    }

    // Verifies lookup returns the repository record for the requested ID.
    @Test
    void getAddressBookByIdReturnsRepositoryRecord() {
        AddressBookModel record = new AddressBookModel(7, "Ada");
        when(repository.findById(7)).thenReturn(Optional.of(record));
        assertEquals(record, service.getAddressBookById(7));
    }

    // Verifies lookup throws a record-specific exception when missing.
    @Test
    void getAddressBookByIdThrowsWhenMissing() {
        when(repository.findById(77)).thenReturn(Optional.empty());
        AddressBookException exception = assertThrows(AddressBookException.class,
                () -> service.getAddressBookById(77));
        assertEquals("Address Book record with id 77 was not found", exception.getMessage());
    }

    // Verifies creation saves the DTO name and returns the saved record.
    @Test
    void createAddressBookSavesRecord() {
        when(repository.save(any(AddressBookModel.class))).thenAnswer(invocation -> {
            AddressBookModel record = invocation.getArgument(0);
            record.setId(1);
            return record;
        });
        AddressBookModel record = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));
        assertEquals(1, record.getId());
        assertEquals("Ada Lovelace", record.getName());
    }

    // Verifies update changes the record name and saves the model.
    @Test
    void updateAddressBookSavesChangedRecord() {
        AddressBookModel record = new AddressBookModel(8, "Ada");
        when(repository.findById(8)).thenReturn(Optional.of(record));
        when(repository.save(record)).thenReturn(record);
        AddressBookModel updated = service.updateAddressBook(8, new AddressBookDTO("Ada Byron"));
        assertEquals("Ada Byron", updated.getName());
        verify(repository).save(record);
    }

    // Verifies update throws a record-specific exception when missing.
    @Test
    void updateAddressBookThrowsWhenMissing() {
        when(repository.findById(77)).thenReturn(Optional.empty());
        assertThrows(AddressBookException.class,
                () -> service.updateAddressBook(77, new AddressBookDTO("Ada Byron")));
    }

    // Verifies deletion delegates to the repository after finding the record.
    @Test
    void deleteAddressBookDeletesRepositoryRecord() {
        AddressBookModel record = new AddressBookModel(9, "Ada");
        when(repository.findById(9)).thenReturn(Optional.of(record));
        assertEquals("Address Book record deleted successfully", service.deleteAddressBook(9));
        verify(repository).delete(record);
    }
}
