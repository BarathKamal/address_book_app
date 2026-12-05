package com.bridgelabz.address_book_app.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the custom missing-address-book exception.
 * Checks message handling and its runtime exception behavior.
 */
class AddressBookExceptionTest {

    // Verifies the exception retains a record-specific message.
    @Test
    void constructorStoresMessage() {
        AddressBookException exception = new AddressBookException("Record 8 was not found");
        assertEquals("Record 8 was not found", exception.getMessage());
    }

    // Verifies the exception preserves a different supplied message exactly.
    @Test
    void constructorPreservesMessageText() {
        String message = "Address Book record with id 77 was not found";
        assertEquals(message, new AddressBookException(message).getMessage());
    }

    // Verifies a null message remains null when supplied.
    @Test
    void constructorAllowsNullMessage() {
        assertNull(new AddressBookException(null).getMessage());
    }

    // Verifies the exception is unchecked.
    @Test
    void exceptionIsRuntimeException() {
        assertTrue(RuntimeException.class.isAssignableFrom(AddressBookException.class));
    }

    // Verifies localized message matches the supplied exception message.
    @Test
    void localizedMessageMatchesMessage() {
        AddressBookException exception = new AddressBookException("Missing record");
        assertEquals("Missing record", exception.getLocalizedMessage());
    }

    // Verifies the exception exposes a stack trace for diagnosis.
    @Test
    void exceptionIncludesStackTrace() {
        AddressBookException exception = new AddressBookException("Missing record");
        assertTrue(exception.getStackTrace().length > 0);
    }
}
