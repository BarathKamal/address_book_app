# Address Book App

## Project description

This repository contains a Spring Boot address book REST API developed in incremental use cases. The API supports creating, listing, retrieving, updating, and deleting address book records, with request validation and friendly error responses.

The application code is developed on `develop` and the `feature/*` branches. The current implementation stores records in memory, so data is cleared when the application stops. Although MySQL connection properties and the MySQL driver are present in the application branch, no repository is currently used to persist records.

## Branch roles in this repository

These descriptions reflect the current branch contents and history:

- **`main`** contains the project README and branch documentation.
- **`develop`** contains the latest integrated application implementation, including the Section 4 missing-ID handling use case.
- **`feature/section_*/uc*`** branches contain incremental implementation stages, named for the section and use case being added. Later feature branches build on earlier application changes.

To run the application, check out `develop` (or a feature branch containing the application code) after cloning.

## Tech stack

| Component | Version or detail |
|---|---|
| Java | 21 |
| Spring Boot | 4.1.2 |
| Maven Wrapper | Maven 3.10.1 |
| REST API | Spring Web |
| Validation | Spring Boot Validation / Jakarta Bean Validation |
| Logging | SLF4J and Logback, with Lombok `@Slf4j` |
| Other dependencies | Lombok, MySQL Connector/J |

## Requirements

- Git
- Java 21 or later

The Maven Wrapper is included on application branches, so a separate Maven installation is not required.

## Clone and run

```bash
git clone <repository-url>
cd address_book_app
git switch develop
```

Run the application:

**Windows PowerShell**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS or Linux**

```bash
./mvnw spring-boot:run
```

The server listens at `http://localhost:8085`.

Build the application with `./mvnw clean package` (Windows: `.\mvnw.cmd clean package`).

## REST API

Base URL: `http://localhost:8085/api/addressbook`

| Method | Path | Description | Success status |
|---|---|---|---|
| `GET` | `/api/addressbook` | List all records | `200 OK` |
| `GET` | `/api/addressbook/{id}` | Get a record by ID | `200 OK` |
| `POST` | `/api/addressbook` | Create a record | `201 Created` |
| `PUT` | `/api/addressbook/{id}` | Update a record | `200 OK` |
| `DELETE` | `/api/addressbook/{id}` | Delete a record | `200 OK` |

Create and update requests accept a JSON body like:

```json
{
  "name": "Ada Lovelace"
}
```

Names must be non-blank and contain letters; spaces, apostrophes, and hyphens are allowed.

### Request examples

```bash
curl -X POST http://localhost:8085/api/addressbook \
  -H "Content-Type: application/json" \
  -d '{"name":"Ada Lovelace"}'

curl http://localhost:8085/api/addressbook
curl http://localhost:8085/api/addressbook/1

curl -X PUT http://localhost:8085/api/addressbook/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Ada Byron"}'

curl -X DELETE http://localhost:8085/api/addressbook/1
```

### Error responses

A missing ID returns `404 Not Found`:

```json
{
  "message": "Address Book record with id 99 was not found"
}
```

Invalid input returns `400 Bad Request`:

```json
{
  "message": "Request validation failed",
  "errors": {
    "name": "Name is required"
  }
}
```

## Configuration and profiles

Application branches configure `dev` as the default profile. Profile files configure logging for `dev`, `staging`, and `prod`. The MySQL settings are not used by the current in-memory service; database setup is not required to run the API.

## Project structure

```text
src/
├── main/
│   ├── java/com/bridgelabz/address_book_app/
│   │   ├── controller/   # REST endpoints
│   │   ├── dto/           # Request data and validation
│   │   ├── exception/     # Application errors and HTTP error responses
│   │   ├── model/         # Address book record
│   │   └── service/       # Address book operations and in-memory storage
│   └── resources/         # Application and profile configuration
└── test/                  # JUnit tests
```

## Development history

- **Section 1:** Created the Spring Boot project and REST controller.
- **Section 2:** Added DTO and Model classes, introduced the Service layer, and stored records in the service.
- **Section 3:** Added Lombok-generated DTO accessors and service logging, then configured logging by application profile.
- **Section 4:** Added name validation, friendly validation errors, and friendly errors for missing address book IDs.

## Tests

From an application branch, run `./mvnw test` (Windows: `.\mvnw.cmd test`).

## License

No license has been specified.
