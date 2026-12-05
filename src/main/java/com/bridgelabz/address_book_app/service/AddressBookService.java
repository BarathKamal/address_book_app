package com.bridgelabz.address_book_app.service;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// sec2 uc3: Ability for the Services Layer to store the AddressBook Data
// sec3 uc2: Use Lombok for logging
/**
 * Stores address book records in memory and logs service operations.
 * Records successful CRUD actions and missing-record outcomes.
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
                .orElse(null);
        log.info("Address book lookup for id {}: {}", id,
                addressBook == null ? "not found" : "found");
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
        Optional<AddressBookModel> optionalAddressBook =
                addressBookList.stream()
                        .filter(addressBook -> addressBook.getId() == id)
                        .findFirst();

        if (optionalAddressBook.isPresent()) {
            AddressBookModel model = optionalAddressBook.get();
            model.setName(dto.getName());
            log.info("Updated address book record with id {}", id);
            return model;
        }

        log.warn("Cannot update address book record; id {} was not found", id);
        return null;
    }

    // Deletes an address book record by ID
    public String deleteAddressBook(int id) {
        boolean isDeleted = addressBookList.removeIf(
                addressBook -> addressBook.getId() == id
        );

        if (isDeleted) {
            log.info("Deleted address book record with id {}", id);
        } else {
            log.warn("Cannot delete address book record; id {} was not found", id);
        }

        return isDeleted
                ? "Address Book record deleted successfully"
                : "Address Book record not found";
    }
}


