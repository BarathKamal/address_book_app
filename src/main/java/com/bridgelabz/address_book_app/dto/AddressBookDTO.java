package com.bridgelabz.address_book_app.dto;

import lombok.Getter;
import lombok.Setter;

// sec2 - uc1: Introducing DTO and Model to AddressBook App
// sec3 - uc1: Use Lombok to generate DTO getters and setters
/**
 * Carries address book request data and uses Lombok for accessors.
 * Generates getter and setter methods for the name property.
 */
@Getter
@Setter
public class AddressBookDTO {

    private String name;

    // Creates an empty request DTO.
    public AddressBookDTO() {
    }

    // Creates a request DTO with the supplied name.
    public AddressBookDTO(String name) {
        this.name = name;
    }
}
