## Address Book App

#### Description

The Address Book App is a Spring Boot REST API application designed to manage address book data through HTTP requests. It follows a layered architecture using Controllers, DTOs, Models, Services, and database integration, with validation and exception handling for reliable data management.

#### Use Case 1: Introducing DTO and Model to AddressBook App

Introduced DTO and Model classes to separate request/response data from application data, establishing the initial structure for handling REST API requests and responses.

#### Use Case 2: Introducing Services Layer in AddressBook App

Introduced the Service Layer to manage business logic and Model operations, using @Autowired for dependency injection between the Controller and Service layers.

#### Section 3 - Use Case 1: Use Lombok to Generate DTO Getters and Setters

Added the Lombok library and applied `@Getter` and `@Setter` to `AddressBookDTO` so Lombok generates its accessor methods during compilation.

#### Section 3 - Use Case 2: Use Lombok for Logging

Applied Lombok's `@Slf4j` to `AddressBookService` and added operation logs for address book retrieval, creation, updates, and deletion. Added ignore rules for generated `log/` and `logs/` directories and `.log` files.

#### Section 3 - Use Case 3: Configure Logging by Application Profile

Added development, staging, and production profiles with profile-specific log levels, console and file patterns, and separate log files. Development is the default active profile.

#### Section 4 - Use Case 1: Validate the Name Field

Added required-field and name-format validation to `AddressBookDTO`, applying it to both create and update REST requests.

#### Section 4 - Use Case 2: Return Friendly Validation Errors

Added a global `@ControllerAdvice` handler that returns HTTP 400 with a clear validation message and field-specific errors when request validation fails.

#### Section 4 - Use Case 3: Return a Friendly Error for a Missing Address Book ID

Added `AddressBookException` and global handling that returns HTTP 404 when an address book ID is not found during retrieval, update, or deletion.
