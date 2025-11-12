# Spring Hash API

This is a simple Spring Boot application that provides an API to accept any input and return its hash using a secure cryptographic hash function (SHA-256).

## Features

- Accepts input data via a POST request.
- Returns the SHA-256 hash of the input data.

## Getting Started

### Prerequisites

- Java 11 or higher
- Maven
- Git

### Installation

1. Clone the repository:

   ```bash
   git clone <repository-url>
   cd spring-hash-api
   ```

2. Build the application using Maven:

   ```bash
   mvn clean install
   ```

### Running the Application

You can run the application using the following command:

```bash
mvn spring-boot:run
```

The application will start on the default port `8080`.

### API Usage

To generate a hash, send a POST request to the `/hash` endpoint with the input data in the request body.

**Example Request:**

```bash
curl -X POST http://localhost:8080/hash -H "Content-Type: application/json" -d '{"input": "your data here"}'
```

**Example Response:**

```json
{
  "hash": "your_generated_hash_here"
}
```

## Cryptographic Hash Function

This application uses the SHA-256 cryptographic hash function, which is part of the SHA-2 family. It is widely used and considered secure for hashing data.

## Running Tests

To run the tests, use the following command:

```bash
mvn test
```

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.