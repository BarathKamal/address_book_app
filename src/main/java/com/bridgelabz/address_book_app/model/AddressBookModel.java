package com.bridgelabz.address_book_app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// sec2 - uc1: Introducing DTO and Model to AddressBook App
// sec4 uc4: Create a JPA entity for AddressBook records.
/**
 * Represents an address book record with an ID and name.
 * Maps the record fields to the address book database table.
 */
@Entity
@Table(name = "address_book")
public class AddressBookModel {

    // Stores the generated primary key for an address book record.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Stores the required name for an address book record.
    @Column(nullable = false)
    private String name;

    // Creates an empty address book record.
    public AddressBookModel() {
    }

    // Creates an address book record with the supplied ID and name.
    public AddressBookModel(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Returns the address book ID
    public int getId() {
        return id;
    }

    // Updates the address book ID
    public void setId(int id) {
        this.id = id;
    }

    // Returns the address book name
    public String getName() {
        return name;
    }

    // Updates the address book name
    public void setName(String name) {
        this.name = name;
    }
}

