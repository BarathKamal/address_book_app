package com.bridgelabz.address_book_app.controller;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import com.bridgelabz.address_book_app.service.AddressBookService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Routes validated address book requests to the service layer.
 * Converts service results into HTTP responses for each endpoint.
 */
@RestController
@RequestMapping("/api/addressbook")
// sec2 uc2: Introducing Services Layer in AddressBook App
public class AddressBookController {

    @Autowired
    private AddressBookService addressBookService;

    // Returns all address book records
    @GetMapping
    public ResponseEntity<List<AddressBookModel>> getAllAddressBooks() {
        return ResponseEntity.ok(
                addressBookService.getAllAddressBooks()
        );
    }

    // Returns an address book record by ID
    @GetMapping("/{id}")
    public ResponseEntity<AddressBookModel> getAddressBookById(
            @PathVariable int id) {

        return ResponseEntity.ok(
                addressBookService.getAddressBookById(id)
        );
    }

    // Creates an address book record
    @PostMapping
    public ResponseEntity<AddressBookModel> createAddressBook(
            @Valid @RequestBody AddressBookDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(addressBookService.createAddressBook(dto));
    }

    // Updates an address book record by ID
    @PutMapping("/{id}")
    public ResponseEntity<AddressBookModel> updateAddressBook(
            @PathVariable int id,
            @Valid @RequestBody AddressBookDTO dto) {

        return ResponseEntity.ok(
                addressBookService.updateAddressBook(id, dto)
        );
    }

    // Deletes an address book record by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAddressBook(
            @PathVariable int id) {

        return ResponseEntity.ok(
                addressBookService.deleteAddressBook(id)
        );
    }
}



