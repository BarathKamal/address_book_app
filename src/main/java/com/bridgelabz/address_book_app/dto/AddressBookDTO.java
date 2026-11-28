package com.bridgelabz.address_book_app.dto;

// sec2 - uc1: Introducing DTO and Model to AddressBook App
public class AddressBookDTO {

    private String name;

    public AddressBookDTO() {
    }

    public AddressBookDTO(String name) {
        this.name = name;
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
