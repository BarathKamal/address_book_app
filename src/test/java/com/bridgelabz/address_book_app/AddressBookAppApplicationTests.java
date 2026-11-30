package com.bridgelabz.address_book_app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests application startup and profile-specific logging configuration. */
@SpringBootTest
class AddressBookAppApplicationTests {

    @Value("${server.port}")
    private int serverPort;

    // Verifies the Spring application context loads successfully.
    @Test
    void contextLoads() {
    }

    // Verifies the application server uses port 8085.
    @Test
    void serverUsesPort8085() throws IOException {
        assertEquals(8085, serverPort);
        assertEquals("dev", loadProperties("application.properties")
                .getProperty("spring.profiles.active"));
    }

    // Verifies development uses detailed application logging.
    @Test
    void developmentProfileUsesDebugApplicationLogs() throws IOException {
        Properties properties = loadProperties("application-dev.properties");

        assertEquals("INFO", properties.getProperty("logging.level.root"));
        assertEquals("DEBUG", properties.getProperty("logging.level.com.bridgelabz.address_book_app"));
        assertEquals("logs/address-book-dev.log", properties.getProperty("logging.file.name"));
    }

    // Verifies staging uses informational logging and its own log file.
    @Test
    void stagingProfileUsesItsOwnLogFile() throws IOException {
        Properties properties = loadProperties("application-staging.properties");

        assertEquals("INFO", properties.getProperty("logging.level.root"));
        assertEquals("INFO", properties.getProperty("logging.level.com.bridgelabz.address_book_app"));
        assertEquals("logs/address-book-staging.log", properties.getProperty("logging.file.name"));
    }

    // Verifies production quiets framework logs and keeps application logs.
    @Test
    void productionProfileUsesWarningRootLevel() throws IOException {
        Properties properties = loadProperties("application-prod.properties");

        assertEquals("WARN", properties.getProperty("logging.level.root"));
        assertEquals("INFO", properties.getProperty("logging.level.com.bridgelabz.address_book_app"));
        assertEquals("logs/address-book-prod.log", properties.getProperty("logging.file.name"));
    }

    // Loads one profile configuration from the application resources.
    private Properties loadProperties(String resourceName) throws IOException {
        Properties properties = new Properties();
        try (InputStream stream = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            assertNotNull(stream, "Expected resource " + resourceName);
            properties.load(stream);
        }
        return properties;
    }
}
