package com.bridgelabz.address_book_app.exception;

/**
 * Signals that an address book record could not be found. */
public class AddressBookException extends RuntimeException {

    // Creates the exception with a record-specific message.
    public AddressBookException(String message) {
        super(message);
    }
}
