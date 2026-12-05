package com.bridgelabz.address_book_app.service;

import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.exception.AddressBookException;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import com.bridgelabz.address_book_app.repository.AddressBookRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// sec2 uc3: Ability for the Services Layer to store the AddressBook Data
// sec3 uc2: Use Lombok for logging
// sec4 uc4: Use the repository to persist AddressBook records.
/**
 * Manages persisted address book records and reports missing IDs.
 * Delegates CRUD operations to the address book repository.
 */
@Service
@Slf4j
public class AddressBookService {

    private final AddressBookRepository addressBookRepository;

    // Creates the service with its address book repository.
    @Autowired
    public AddressBookService(AddressBookRepository addressBookRepository) {
        this.addressBookRepository = addressBookRepository;
    }

    // Returns all address book records
    public List<AddressBookModel> getAllAddressBooks() {
        List<AddressBookModel> addressBooks = addressBookRepository.findAll();
        log.info("Retrieved {} address book records", addressBooks.size());
        return addressBooks;
    }

    // Returns an address book record by ID
    public AddressBookModel getAddressBookById(int id) {
        AddressBookModel addressBook = addressBookRepository.findById(id)
                .orElseThrow(() -> addressBookNotFound(id));
        log.info("Retrieved address book record with id {}", id);
        return addressBook;
    }

    // Creates and stores a new address book record.
    public AddressBookModel createAddressBook(AddressBookDTO dto) {
        AddressBookModel model = new AddressBookModel();
        model.setName(dto.getName());
        model = addressBookRepository.save(model);
        log.info("Created address book record with id {}", model.getId());
        return model;
    }

    // Updates an existing address book record
    public AddressBookModel updateAddressBook(int id, AddressBookDTO dto) {
        AddressBookModel model = addressBookRepository.findById(id)
                .orElseThrow(() -> addressBookNotFound(id));
        model.setName(dto.getName());
        model = addressBookRepository.save(model);
        log.info("Updated address book record with id {}", id);
        return model;
    }

    // Deletes an address book record by ID
    public String deleteAddressBook(int id) {
        AddressBookModel model = addressBookRepository.findById(id)
                .orElseThrow(() -> addressBookNotFound(id));
        addressBookRepository.delete(model);
        log.info("Deleted address book record with id {}", id);
        return "Address Book record deleted successfully";
    }

    // Creates the missing-record exception for the requested ID.
    private AddressBookException addressBookNotFound(int id) {
        log.warn("Address book record with id {} was not found", id);
        return new AddressBookException("Address Book record with id " + id + " was not found");
    }
}


