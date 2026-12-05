package com.bridgelabz.address_book_app.controller;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Maps address book HTTP requests to address book response models.
 * Returns sample records for the supported CRUD endpoint methods.
 */
@RestController
@RequestMapping("/api/addressbook")
// sec2 - uc1: Introducing DTO and Model to AddressBook App
public class AddressBookController {

    // Returns all address book records
    @GetMapping
    public ResponseEntity<List<AddressBookModel>> getAllAddressBooks() {
        List<AddressBookModel> addressBooks = List.of(
                new AddressBookModel(1, "Dhoni")
        );

        return ResponseEntity.ok(addressBooks);
    }

    // Returns an address book record by ID
    @GetMapping("/{id}")
    public ResponseEntity<AddressBookModel> getAddressBookById(
            @PathVariable int id) {

        AddressBookModel model = new AddressBookModel(id, "Barath");

        return ResponseEntity.ok(model);
    }

    // Creates an address book record using DTO
    @PostMapping
    public ResponseEntity<AddressBookModel> createAddressBook(
            @RequestBody AddressBookDTO addressBookDTO) {

        AddressBookModel model = new AddressBookModel(
                1,
                addressBookDTO.getName()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    // Updates an address book record using DTO
    @PutMapping("/{id}")
    public ResponseEntity<AddressBookModel> updateAddressBook(
            @PathVariable int id,
            @RequestBody AddressBookDTO addressBookDTO) {

        AddressBookModel model = new AddressBookModel(
                id,
                addressBookDTO.getName()
        );

        return ResponseEntity.ok(model);
    }

    // Deletes an address book record by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAddressBook(
            @PathVariable int id) {

        return ResponseEntity.ok(
                "Address Book record deleted successfully: " + id
        );
    }
}


