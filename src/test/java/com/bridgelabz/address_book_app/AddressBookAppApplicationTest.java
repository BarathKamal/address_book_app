package com.bridgelabz.address_book_app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the Address Book Spring Boot application entry point.
 * Checks its configuration annotation, main method, and base properties.
 */
class AddressBookAppApplicationTest {

    // Verifies the application class is configured as a Spring Boot application.
    @Test
    void applicationHasSpringBootAnnotation() {
        assertNotNull(AddressBookAppApplication.class.getAnnotation(SpringBootApplication.class));
    }

    // Verifies the application class is in the expected package.
    @Test
    void applicationUsesAddressBookPackage() {
        assertEquals("com.bridgelabz.address_book_app",
                AddressBookAppApplication.class.getPackageName());
    }

    // Verifies the standard application main method exists.
    @Test
    void applicationHasStandardMainMethod() throws NoSuchMethodException {
        Method mainMethod = AddressBookAppApplication.class.getMethod("main", String[].class);
        assertEquals(void.class, mainMethod.getReturnType());
    }

    // Verifies the application main method is public and static.
    @Test
    void mainMethodIsPublicAndStatic() throws NoSuchMethodException {
        int modifiers = AddressBookAppApplication.class
                .getMethod("main", String[].class).getModifiers();
        assertTrue(Modifier.isPublic(modifiers));
        assertTrue(Modifier.isStatic(modifiers));
    }

    // Verifies application.properties defines the expected application name.
    @Test
    void propertiesDefineApplicationName() throws IOException {
        assertEquals("address_book_app", loadProperties().getProperty("spring.application.name"));
    }

    // Verifies application.properties configures the expected server port.
    @Test
    void propertiesDefineServerPort() throws IOException {
        assertEquals("8085", loadProperties().getProperty("server.port"));
    }

    // Loads application.properties from the test classpath.
    private Properties loadProperties() throws IOException {
        Properties properties = new Properties();
        try (var input = new ClassPathResource("application.properties").getInputStream()) {
            properties.load(input);
        }
        return properties;
    }
}
