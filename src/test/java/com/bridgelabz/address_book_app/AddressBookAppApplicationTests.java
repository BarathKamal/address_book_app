package com.bridgelabz.address_book_app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Verifies the Spring application starts with its configured server port. */
@SpringBootTest
class AddressBookAppApplicationTests {

    @Value("${server.port}")
    private int serverPort;

    // Verifies the Spring application context loads successfully
    @Test
    void contextLoads() {
    }

    // Verifies the application server is configured to use port 8085.
    @Test
    void serverUsesPort8085() {
        assertEquals(8085, serverPort);
    }

}
