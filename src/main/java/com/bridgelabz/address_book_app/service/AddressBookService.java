package com.bridgelabz.address_book_app.service;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.model.AddressBookModel;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// sec2 uc3: Ability for the Services Layer to store the AddressBook Data
/**
 * Stores address book records in memory and provides CRUD operations.
 * Assigns record IDs and supports lookup, update, and deletion by ID.
 */
@Service
public class AddressBookService {

    private final List<AddressBookModel> addressBookList = new ArrayList<>();
    private int nextId = 1;

    // Returns all address book records
    public List<AddressBookModel> getAllAddressBooks() {
        return addressBookList;
    }

    // Returns an address book record by ID
    public AddressBookModel getAddressBookById(int id) {
        return addressBookList.stream()
                .filter(addressBook -> addressBook.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Creates and stores a new address book record
    public AddressBookModel createAddressBook(AddressBookDTO dto) {
        AddressBookModel model = new AddressBookModel(
                nextId++,
                dto.getName()
        );

        addressBookList.add(model);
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
            return model;
        }

        return null;
    }

    // Deletes an address book record by ID
    public String deleteAddressBook(int id) {
        boolean isDeleted = addressBookList.removeIf(
                addressBook -> addressBook.getId() == id
        );

        return isDeleted
                ? "Address Book record deleted successfully"
                : "Address Book record not found";
    }
}


