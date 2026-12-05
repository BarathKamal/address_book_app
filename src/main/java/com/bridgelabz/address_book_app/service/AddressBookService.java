package com.bridgelabz.address_book_app.service;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;

import org.springframework.stereotype.Service;

import java.util.List;

// sec2 - uc2: Introducing Services Layer in AddressBook App
/**
 * Provides the address book operations used by the REST controller.
 * Builds record models for listing, lookup, creation, update, and deletion.
 */
@Service
public class AddressBookService {

    // Returns all address book records
    public List<AddressBookModel> getAllAddressBooks() {
        return List.of(
                new AddressBookModel(1, "Dhoni")
        );
    }

    // Returns an address book record by ID
    public AddressBookModel getAddressBookById(int id) {
        return new AddressBookModel(id, "Dhoni");
    }

    // Creates an address book Model from DTO
    public AddressBookModel createAddressBook(AddressBookDTO dto) {
        return new AddressBookModel(1, dto.getName());
    }

    // Updates an address book Model using DTO
    public AddressBookModel updateAddressBook(int id, AddressBookDTO dto) {
        return new AddressBookModel(id, dto.getName());
    }

    // Handles deletion of an address book record
    public String deleteAddressBook(int id) {
        return "Address Book record deleted successfully: " + id;
    }
}

