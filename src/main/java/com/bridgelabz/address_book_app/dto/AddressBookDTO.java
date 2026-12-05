package com.bridgelabz.address_book_app.dto;

// sec2 - uc1: Introducing DTO and Model to AddressBook App
/**
 * Carries address book input data from API requests.
 * Provides the name value accepted by create and update operations.
 */
public class AddressBookDTO {

    private String name;

    // Creates an empty request DTO.
    public AddressBookDTO() {
    }

    // Creates a request DTO with the supplied name.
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
