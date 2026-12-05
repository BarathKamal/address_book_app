package com.bridgelabz.address_book_app.repository;

import com.bridgelabz.address_book_app.model.AddressBookModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// sec4 uc4: Create the repository layer for AddressBook records.
/**
 * Provides database operations for address book records.
 * Inherits CRUD methods for the AddressBookModel entity.
 */
@Repository
public interface AddressBookRepository extends JpaRepository<AddressBookModel, Integer> {
}
