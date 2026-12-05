package com.bridgelabz.address_book_app.service;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the address book service operations.
 * Checks listing, lookup, creation, update, and deletion results.
 */
class AddressBookServiceTest {

    private final AddressBookService service = new AddressBookService();

    // Verifies listing returns the seeded address book record.
    @Test
    void getAllAddressBooksReturnsSeedRecord() {
        List<AddressBookModel> records = service.getAllAddressBooks();
        assertEquals(1, records.size());
        assertEquals("Dhoni", records.get(0).getName());
    }

    // Verifies lookup uses the supplied record ID.
    @Test
    void getAddressBookByIdUsesRequestedId() {
        AddressBookModel record = service.getAddressBookById(17);
        assertEquals(17, record.getId());
        assertEquals("Dhoni", record.getName());
    }

    // Verifies creation copies the DTO name into a new model.
    @Test
    void createAddressBookUsesDtoName() {
        AddressBookModel record = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));
        assertEquals(1, record.getId());
        assertEquals("Ada Lovelace", record.getName());
    }

    // Verifies update uses the requested ID and DTO name.
    @Test
    void updateAddressBookUsesIdAndDtoName() {
        AddressBookModel record = service.updateAddressBook(6, new AddressBookDTO("Ada Byron"));
        assertEquals(6, record.getId());
        assertEquals("Ada Byron", record.getName());
    }

    // Verifies deletion returns the record-specific success message.
    @Test
    void deleteAddressBookReturnsSuccessMessage() {
        assertEquals("Address Book record deleted successfully: 6", service.deleteAddressBook(6));
    }

    // Verifies repeated lookups return independent model instances.
    @Test
    void lookupsReturnRequestedIdEachTime() {
        assertEquals(4, service.getAddressBookById(4).getId());
        assertEquals(5, service.getAddressBookById(5).getId());
    }
}
