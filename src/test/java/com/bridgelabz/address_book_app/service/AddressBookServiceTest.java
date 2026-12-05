package com.bridgelabz.address_book_app.service;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.exception.AddressBookException;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the address book service operations.
 * Checks listing, lookup, creation, update, and deletion results.
 */
class AddressBookServiceTest {

    private final AddressBookService service = new AddressBookService();

    // Verifies a new service starts with no stored records.
    @Test
    void getAllAddressBooksStartsEmpty() {
        List<AddressBookModel> records = service.getAllAddressBooks();
        assertEquals(0, records.size());
    }

    // Verifies lookup throws the custom exception when the ID is missing.
    @Test
    void getAddressBookByIdThrowsWhenMissing() {
        AddressBookException exception = assertThrows(AddressBookException.class,
                () -> service.getAddressBookById(17));
        assertEquals("Address Book record with id 17 was not found", exception.getMessage());
    }

    // Verifies creation copies the DTO name into a new model.
    @Test
    void createAddressBookUsesDtoName() {
        AddressBookModel record = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));
        assertEquals(1, record.getId());
        assertEquals("Ada Lovelace", record.getName());
        assertEquals(1, service.getAllAddressBooks().size());
        assertEquals("Ada Lovelace", service.getAddressBookById(record.getId()).getName());
    }

    // Verifies update uses the requested ID and DTO name.
    @Test
    void updateAddressBookUsesIdAndDtoName() {
        AddressBookModel created = service.createAddressBook(new AddressBookDTO("Ada"));
        AddressBookModel record = service.updateAddressBook(created.getId(), new AddressBookDTO("Ada Byron"));
        assertEquals(created.getId(), record.getId());
        assertEquals("Ada Byron", record.getName());
    }

    // Verifies update throws the custom exception for an unknown ID.
    @Test
    void updateAddressBookThrowsWhenMissing() {
        assertThrows(AddressBookException.class,
                () -> service.updateAddressBook(77, new AddressBookDTO("Ada Byron")));
    }

    // Verifies deletion returns the record-specific success message.
    @Test
    void deleteAddressBookReturnsSuccessMessage() {
        AddressBookModel created = service.createAddressBook(new AddressBookDTO("Ada"));
        assertEquals("Address Book record deleted successfully", service.deleteAddressBook(created.getId()));
        assertEquals(0, service.getAllAddressBooks().size());
        assertThrows(AddressBookException.class, () -> service.deleteAddressBook(created.getId()));
    }

    // Verifies successful creation writes an INFO log message.
    @Test
    void createAddressBookWritesInfoLog() {
        Logger logger = (Logger) LoggerFactory.getLogger(AddressBookService.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.setLevel(Level.INFO);
        logger.addAppender(appender);

        try {
            service.createAddressBook(new AddressBookDTO("Ada Lovelace"));
            assertTrue(appender.list.stream().anyMatch(event -> event.getFormattedMessage()
                    .equals("Created address book record with id 1")));
        } finally {
            logger.detachAppender(appender);
            appender.stop();
            logger.setLevel(originalLevel);
        }
    }
}
