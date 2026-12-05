package com.bridgelabz.address_book_app.service;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.exception.AddressBookException;
import com.bridgelabz.address_book_app.model.AddressBookModel;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// sec2 uc3: Ability for the Services Layer to store the AddressBook Data
// sec3 uc2: Use Lombok for logging
/**
 * Stores address book records in memory and reports missing IDs.
 * Provides CRUD operations and a consistent exception for unknown IDs.
 */
@Service
@Slf4j
public class AddressBookService {

    private final List<AddressBookModel> addressBookList = new ArrayList<>();
    private int nextId = 1;

    // Returns all address book records
    public List<AddressBookModel> getAllAddressBooks() {
        log.info("Retrieved {} address book records", addressBookList.size());
        return addressBookList;
    }

    // Returns an address book record by ID
    public AddressBookModel getAddressBookById(int id) {
        AddressBookModel addressBook = addressBookList.stream()
                .filter(record -> record.getId() == id)
                .findFirst()
                .orElseThrow(() -> addressBookNotFound(id));
        log.info("Retrieved address book record with id {}", id);
        return addressBook;
    }

    // Creates and stores a new address book record
    public AddressBookModel createAddressBook(AddressBookDTO dto) {
        AddressBookModel model = new AddressBookModel(
                nextId++,
                dto.getName()
        );

        addressBookList.add(model);
        log.info("Created address book record with id {}", model.getId());
        return model;
    }

    // Updates an existing address book record
    public AddressBookModel updateAddressBook(int id, AddressBookDTO dto) {
        AddressBookModel model = addressBookList.stream()
                .filter(addressBook -> addressBook.getId() == id)
                .findFirst()
                .orElseThrow(() -> addressBookNotFound(id));

        model.setName(dto.getName());
        log.info("Updated address book record with id {}", id);
        return model;
    }

    // Deletes an address book record by ID
    public String deleteAddressBook(int id) {
        boolean isDeleted = addressBookList.removeIf(
                addressBook -> addressBook.getId() == id
        );

        if (!isDeleted) {
            throw addressBookNotFound(id);
        }

        log.info("Deleted address book record with id {}", id);
        return "Address Book record deleted successfully";
    }

    // Creates the missing-record exception for the requested ID.
    private AddressBookException addressBookNotFound(int id) {
        log.warn("Address book record with id {} was not found", id);
        return new AddressBookException("Address Book record with id " + id + " was not found");
    }
}


