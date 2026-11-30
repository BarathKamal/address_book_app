package com.bridgelabz.address_book_app.dto;

import lombok.Getter;
import lombok.Setter;

// sec2 - uc1: Introducing DTO and Model to AddressBook App
// sec3 - uc1: Use Lombok to generate DTO getters and setters
@Getter
@Setter
public class AddressBookDTO {

    private String name;

    public AddressBookDTO() {
    }

    public AddressBookDTO(String name) {
        this.name = name;
    }
}
