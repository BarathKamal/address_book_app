package com.bridgelabz.address_book_app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

// sec2 - uc1: Introducing DTO and Model to AddressBook App
// sec3 - uc1: Use Lombok to generate DTO getters and setters
@Getter
@Setter
public class AddressBookDTO {

    @NotBlank(message = "Name is required")
    @Pattern(
            regexp = "^[\\p{L}]+(?:[ '-][\\p{L}]+)*$",
            message = "Name must contain letters and may include spaces, apostrophes, or hyphens"
    )
    private String name;

    public AddressBookDTO() {
    }

    public AddressBookDTO(String name) {
        this.name = name;
    }
}
