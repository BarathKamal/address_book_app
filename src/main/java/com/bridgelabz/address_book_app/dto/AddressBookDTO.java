package com.bridgelabz.address_book_app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

// sec2 - uc1: Introducing DTO and Model to AddressBook App
// sec3 - uc1: Use Lombok to generate DTO getters and setters
/**
 * Carries request data and validates address book names.
 * Uses Jakarta constraints to enforce the accepted name format.
 */
@Getter
@Setter
public class AddressBookDTO {

    @NotBlank(message = "Name is required")
    @Pattern(
            regexp = "^[\\p{L}]+(?:[ '-][\\p{L}]+)*$",
            message = "Name must contain letters and may include spaces, apostrophes, or hyphens"
    )
    private String name;

    // Creates an empty request DTO.
    public AddressBookDTO() {
    }

    // Creates a request DTO with the supplied name.
    public AddressBookDTO(String name) {
        this.name = name;
    }
}
