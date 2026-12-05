package com.bridgelabz.address_book_app.model;

// sec2 - uc1: Introducing DTO and Model to AddressBook App
/**
 * Represents an address book record with an ID and name.
 * Exposes constructors and accessors for both record fields.
 */
public class AddressBookModel {

    private int id;
    private String name;

    // Creates an empty address book record.
    public AddressBookModel() {
    }

    // Creates an address book record with the supplied ID and name.
    public AddressBookModel(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Returns the address book ID
    public int getId() {
        return id;
    }

    // Updates the address book ID
    public void setId(int id) {
        this.id = id;
    }

    // Returns the address book name
    public String getName() {
        return name;
    }

    // Updates the address book name
    public void setName(String name) {
        this.name = name;
    }
}

