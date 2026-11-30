package com.bridgelabz.address_book_app;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.core.read.ListAppender;
import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.service.AddressBookService;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests startup, in-memory operations, and Lombok-generated service logging. */
@SpringBootTest
class AddressBookAppApplicationTests {

    @Value("${server.port}")
    private int serverPort;

    // Verifies the Spring application context loads successfully.
    @Test
    void contextLoads() {
    }

    // Verifies the application server uses port 8085.
    @Test
    void serverUsesPort8085() {
        assertEquals(8085, serverPort);
    }

    // Verifies a new service starts with no records.
    @Test
    void serviceStartsWithEmptyAddressBook() {
        assertTrue(new AddressBookService().getAllAddressBooks().isEmpty());
    }

    // Verifies Lombok's service logger records create and missing-delete operations.
    @Test
    void serviceLogsOperations() {
        Logger logger = (Logger) LoggerFactory.getLogger(AddressBookService.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ch.qos.logback.classic.spi.ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.setLevel(Level.INFO);
        logger.addAppender(appender);

        try {
            AddressBookService service = new AddressBookService();
            service.createAddressBook(new AddressBookDTO("Ada Lovelace"));
            service.deleteAddressBook(99);

            assertTrue(appender.list.stream()
                    .anyMatch(event -> event.getFormattedMessage()
                            .equals("Created address book record with id 1")));
            assertTrue(appender.list.stream()
                    .anyMatch(event -> event.getFormattedMessage()
                            .equals("Cannot delete address book record; id 99 was not found")));
        } finally {
            logger.detachAppender(appender);
            appender.stop();
            logger.setLevel(originalLevel);
        }
    }

    // Verifies the service still updates the record's name.
    @Test
    void serviceUpdatesAddressBook() {
        AddressBookService service = new AddressBookService();
        var created = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));

        var updated = service.updateAddressBook(created.getId(), new AddressBookDTO("Ada Byron"));

        assertEquals("Ada Byron", updated.getName());
    }
}
