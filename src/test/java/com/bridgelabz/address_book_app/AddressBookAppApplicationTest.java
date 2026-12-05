package com.bridgelabz.address_book_app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the Address Book Spring Boot application entry point.
 * Checks its configuration, main method, package, and startup settings.
 */
@SpringBootTest
class AddressBookAppApplicationTest {

    @Value("${server.port}")
    private int serverPort;

    // Verifies the Spring application context loads successfully.
    @Test
    void contextLoads() {
    }

    // Verifies the application server is configured to use port 8085.
    @Test
    void serverUsesPort8085() {
        assertEquals(8085, serverPort);
    }

    // Verifies the application class has the Spring Boot configuration annotation.
    @Test
    void applicationHasSpringBootAnnotation() {
        assertNotNull(AddressBookAppApplication.class
                .getAnnotation(org.springframework.boot.autoconfigure.SpringBootApplication.class));
    }

    // Verifies the application class belongs to the address book package.
    @Test
    void applicationUsesAddressBookPackage() {
        assertEquals("com.bridgelabz.address_book_app",
                AddressBookAppApplication.class.getPackageName());
    }

    // Verifies the application exposes a main method with the standard signature.
    @Test
    void applicationHasStandardMainMethod() throws NoSuchMethodException {
        Method mainMethod = AddressBookAppApplication.class.getMethod("main", String[].class);

        assertEquals(void.class, mainMethod.getReturnType());
    }

    // Verifies the application main method is public and static.
    @Test
    void mainMethodIsPublicAndStatic() throws NoSuchMethodException {
        Method mainMethod = AddressBookAppApplication.class.getMethod("main", String[].class);
        int modifiers = mainMethod.getModifiers();

        assertTrue(Modifier.isPublic(modifiers));
        assertTrue(Modifier.isStatic(modifiers));
    }
}
