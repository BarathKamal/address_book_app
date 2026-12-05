package com.bridgelabz.address_book_app;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.bridgelabz.address_book_app.controller.AddressBookController;
import com.bridgelabz.address_book_app.dto.AddressBookDTO;
import com.bridgelabz.address_book_app.exception.AddressBookException;
import com.bridgelabz.address_book_app.exception.GlobalExceptionHandler;
import com.bridgelabz.address_book_app.model.AddressBookModel;
import com.bridgelabz.address_book_app.repository.AddressBookRepository;
import com.bridgelabz.address_book_app.service.AddressBookService;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.MethodParameter;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests the integrated API, validation, logging, and missing-ID behavior. */
@SpringBootTest
class AddressBookAppApplicationTests {

    @Autowired
    private Validator validator;

    @Value("${server.port}")
    private int serverPort;

    // Verifies the Spring application context loads successfully.
    @Test
    void contextLoads() {
    }

    // Verifies the application server uses port 8085.
    @Test
    void serverUsesPort8085() {
        assertEquals(8085, serverPort);
    }

    // Verifies supported address book name formats pass validation.
    @Test
    void acceptsSupportedNameFormats() {
        assertTrue(validator.validate(new AddressBookDTO("Ada Lovelace")).isEmpty());
        assertTrue(validator.validate(new AddressBookDTO("O'Connor")).isEmpty());
        assertTrue(validator.validate(new AddressBookDTO("Jean-Luc")).isEmpty());
    }

    // Verifies blank and malformed names fail validation.
    @Test
    void rejectsBlankAndMalformedNames() {
        Set<ConstraintViolation<AddressBookDTO>> blankErrors =
                validator.validate(new AddressBookDTO(" "));
        Set<ConstraintViolation<AddressBookDTO>> malformedErrors =
                validator.validate(new AddressBookDTO("Ada123"));

        assertTrue(blankErrors.stream()
                .anyMatch(error -> error.getMessage().equals("Name is required")));
        assertTrue(malformedErrors.stream()
                .anyMatch(error -> error.getMessage().startsWith("Name must contain letters")));
    }

    // Verifies records can be created, listed, retrieved, updated, and deleted.
    @Test
    void serviceSupportsCrudOperations() {
        AddressBookRepository repository = mock(AddressBookRepository.class);
        AddressBookModel storedRecord = new AddressBookModel();
        when(repository.save(any(AddressBookModel.class))).thenAnswer(invocation -> {
            AddressBookModel record = invocation.getArgument(0);
            if (record.getId() == 0) {
                record.setId(1);
            }
            storedRecord.setId(record.getId());
            storedRecord.setName(record.getName());
            return storedRecord;
        });
        when(repository.findAll()).thenReturn(List.of(storedRecord), List.of());
        when(repository.findById(1)).thenReturn(
                Optional.of(storedRecord), Optional.of(storedRecord), Optional.of(storedRecord));
        AddressBookService service = new AddressBookService(repository);
        AddressBookModel created = service.createAddressBook(new AddressBookDTO("Ada Lovelace"));

        List<AddressBookModel> records = service.getAllAddressBooks();
        assertEquals(1, records.size());
        assertEquals("Ada Lovelace", service.getAddressBookById(created.getId()).getName());
        assertEquals("Ada Byron",
                service.updateAddressBook(created.getId(), new AddressBookDTO("Ada Byron")).getName());
        assertEquals("Address Book record deleted successfully",
                service.deleteAddressBook(created.getId()));
        assertTrue(service.getAllAddressBooks().isEmpty());
    }

    // Verifies lookup of an unknown ID throws the custom exception.
    @Test
    void missingLookupThrowsAddressBookException() {
        AddressBookService service = serviceWithEmptyRepository();
        assertThrows(AddressBookException.class,
                () -> service.getAddressBookById(77));
    }

    // Verifies update of an unknown ID throws the custom exception.
    @Test
    void missingUpdateThrowsAddressBookException() {
        AddressBookService service = serviceWithEmptyRepository();
        assertThrows(AddressBookException.class,
                () -> service.updateAddressBook(77, new AddressBookDTO("Ada")));
    }

    // Verifies deletion of an unknown ID throws the custom exception.
    @Test
    void missingDeleteThrowsAddressBookException() {
        AddressBookService service = serviceWithEmptyRepository();
        assertThrows(AddressBookException.class,
                () -> service.deleteAddressBook(77));
    }

    // Verifies the global missing-record handler responds with HTTP 404.
    @Test
    void missingRecordHandlerReturnsNotFound() {
        String message = "Address Book record with id 77 was not found";
        ResponseEntity<Map<String, String>> response =
                new GlobalExceptionHandler().handleAddressBookNotFound(
                        new AddressBookException(message));

        assertEquals(404, response.getStatusCode().value());
        assertEquals(message, response.getBody().get("message"));
    }

    // Verifies validation responses prefer the required-field message.
    @Test
    void validationHandlerPrioritizesRequiredMessage() throws Exception {
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new AddressBookDTO(), "addressBookDTO");
        bindingResult.addError(new FieldError("addressBookDTO", "name", null, false,
                new String[]{"Pattern"}, null, "Name must contain letters"));
        bindingResult.addError(new FieldError("addressBookDTO", "name", null, false,
                new String[]{"NotBlank"}, null, "Name is required"));

        ResponseEntity<Map<String, Object>> response =
                new GlobalExceptionHandler().handleValidationErrors(
                        invalidRequest(bindingResult));

        @SuppressWarnings("unchecked")
        Map<String, String> errors = (Map<String, String>) response.getBody().get("errors");
        assertEquals(400, response.getStatusCode().value());
        assertEquals("Name is required", errors.get("name"));
    }

    // Verifies the service emits operation messages through its Lombok logger.
    @Test
    void serviceEmitsCreateLogMessage() {
        Logger logger = (Logger) LoggerFactory.getLogger(AddressBookService.class);
        Level originalLevel = logger.getLevel();
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.setLevel(Level.INFO);
        logger.addAppender(appender);

        try {
            AddressBookRepository repository = mock(AddressBookRepository.class);
            when(repository.save(any(AddressBookModel.class))).thenAnswer(invocation -> {
                AddressBookModel record = invocation.getArgument(0);
                record.setId(1);
                return record;
            });
            new AddressBookService(repository).createAddressBook(
                    new AddressBookDTO("Ada Lovelace"));

            assertTrue(appender.list.stream()
                    .anyMatch(event -> event.getFormattedMessage()
                            .equals("Created address book record with id 1")));
        } finally {
            logger.detachAppender(appender);
            appender.stop();
            logger.setLevel(originalLevel);
        }
    }

    // Creates a service whose repository does not contain the requested record.
    private AddressBookService serviceWithEmptyRepository() {
        AddressBookRepository repository = mock(AddressBookRepository.class);
        when(repository.findById(77)).thenReturn(Optional.empty());
        return new AddressBookService(repository);
    }

    // Builds a validation exception for the create endpoint.
    private MethodArgumentNotValidException invalidRequest(
            BeanPropertyBindingResult bindingResult) throws Exception {
        MethodParameter parameter = new MethodParameter(
                AddressBookController.class.getMethod(
                        "createAddressBook", AddressBookDTO.class),
                0);
        return new MethodArgumentNotValidException(parameter, bindingResult);
    }
}
