# Address Book App

A Spring Boot REST API for creating and managing address book records. The project was built in incremental use cases, with feature branches for each stage and an integrated implementation on `develop`.

## Project description

The API supports creating, listing, retrieving, updating, and deleting address book records. It validates names and returns clear error responses for invalid requests and missing records.

The current service stores records in memory. All records are cleared when the application stops. MySQL connection settings and the driver are present, but the current service does not use a database repository.

## Branch roles

These descriptions reflect the branches and implementation currently in the repository:

- **`main`** contains the project README and branch documentation.
- **`develop`** contains the integrated application implementation, including name validation, friendly error responses, missing-ID handling, and tests.
- **`feature/section_*/uc*`** branches contain incremental project stages. Their names identify the section and use case being implemented; later branches build on earlier work.

Check out `develop` to run the integrated application.

## Tech stack

| Component | Version or detail |
|---|---|
| Java | 21 |
| Spring Boot | 4.1.2 |
| Maven Wrapper | Included |
| Spring Web | REST endpoints |
| Spring Boot Validation | Jakarta Bean Validation |
| Lombok | DTO accessors and logging |
| MySQL Connector/J | Included; not used for current in-memory storage |
| Testing | Spring Boot Test / JUnit |

## Requirements

- Git
- Java 21

The Maven Wrapper is included, so a separate Maven installation is not required.

## Clone and run

```bash
git clone <repository-url>
cd address_book_app
git switch develop
```

Start the application:

**Windows PowerShell**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS or Linux**

```bash
./mvnw spring-boot:run
```

The API will be available at:

```text
http://localhost:8084
```

Build the application:

```bash
./mvnw clean package
```

On Windows, use:

```powershell
.\mvnw.cmd clean package
```

## REST API

Base URL:

```text
http://localhost:8084/api/addressbook
```

| Method | Path | Description | Success status |
|---|---|---|---|
| `GET` | `/api/addressbook` | List all records | `200 OK` |
| `GET` | `/api/addressbook/{id}` | Retrieve a record by ID | `200 OK` |
| `POST` | `/api/addressbook` | Create a record | `201 Created` |
| `PUT` | `/api/addressbook/{id}` | Update a record | `200 OK` |
| `DELETE` | `/api/addressbook/{id}` | Delete a record | `200 OK` |

Create and update requests use this JSON body:

```json
{
  "name": "Ada Lovelace"
}
```

Names must not be blank and must contain letters. Spaces, apostrophes, and hyphens are allowed.

### Request examples

```bash
curl -X POST http://localhost:8084/api/addressbook \
  -H "Content-Type: application/json" \
  -d '{"name":"Ada Lovelace"}'

curl http://localhost:8084/api/addressbook
curl http://localhost:8084/api/addressbook/1

curl -X PUT http://localhost:8084/api/addressbook/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Ada Byron"}'

curl -X DELETE http://localhost:8084/api/addressbook/1
```

### Error responses

Requests for an ID that does not exist return `404 Not Found`:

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

## Configuration

The application uses the `dev` profile by default. Profile-specific logging configuration is provided for `dev`, `staging`, and `prod`.

The current service does not require MySQL to run. The datasource properties and MySQL driver are present in the project, but records are stored in memory.

## Project structure

```text
src/
├── main/
│   ├── java/com/bridgelabz/address_book_app/
│   │   ├── controller/   # REST endpoints
│   │   ├── dto/          # Request data and validation
│   │   ├── exception/    # Application exceptions and error responses
│   │   ├── model/        # Address book record
│   │   └── service/      # Address book operations and in-memory storage
│   └── resources/        # Application and profile configuration
└── test/                 # JUnit tests
```

## Development history

- **Section 1:** Created the Spring Boot project and REST controller.
- **Section 2:** Added DTO and model classes, introduced the service layer, and stored records in the service.
- **Section 3:** Added Lombok DTO accessors and service logging, then configured logging by profile.
- **Section 4:** Added name validation, friendly validation errors, and friendly errors for missing address book IDs.

## Tests

From the `develop` branch, run:

```bash
./mvnw test
```

On Windows:

```powershell
.\mvnw.cmd test
```

## License

No license has been specified.
