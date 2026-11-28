package com.bridgelabz.address_book_app.model;

// sec2 - uc1: Introducing DTO and Model to AddressBook App
public class AddressBookModel {

    private int id;
    private String name;

    public AddressBookModel() {
    }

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

