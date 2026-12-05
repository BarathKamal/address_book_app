package com.bridgelabz.address_book_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// sec1 uc1: Create Address Book Spring Project

/**
 * Boots the Address Book Spring Boot application.
 * Starts component scanning and Spring Boot auto-configuration.
 */
@SpringBootApplication
public class AddressBookAppApplication {

    // Starts the embedded server and application context.
    public static void main(String[] args) {
        SpringApplication.run(AddressBookAppApplication.class, args);
    }

}
