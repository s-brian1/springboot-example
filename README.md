# springboot-example

## Problem
Provide a minimal HTTP API that accepts arbitrary input and returns a secure cryptographic hash of that input. Useful for checking integrity, fingerprinting, or learning how to expose crypto primitives over HTTP.

## Solution
This project is a small Spring Boot service that exposes a /hash endpoint. It accepts input (plain text or JSON) and returns a hex-encoded cryptographic hash. The default algorithm is SHA-256 (secure and widely supported). The code is small, easily testable, and containerizable.

## Features
- POST /hash accepts raw body or JSON { "input": "..." }.
- Query param `algorithm` to pick a hashing algorithm (e.g., SHA-256, SHA-512, SHA3-256) if supported.
- Returns JSON: { "algorithm": "...", "hash": "..." }.
- Makefile targets for build, run, docker, test, and clean.

## Security notes
- SHA-256 is used by default. For non-password use (fingerprints/integrity) SHA-256 or SHA-512 are appropriate.
- Do not use this service to store or validate passwords. Use a password hashing function (bcrypt, Argon2) for that purpose.
- Input is not rate-limited in this example — add rate-limiting / request size checks for production.

## Quick start (development)
Prerequisites: Java 17+, Maven, Docker (optional)

1. Build
   - Using Maven:
     mvn -DskipTests package
   - Or with the provided Makefile:
     make build

2. Run
   - Java:
     java -jar target/*.jar
   - With Makefile:
     make run
   - The service listens on port 8080 by default.

3. Example requests
   - Plain-text POST:
     curl -X POST --data 'hello' http://localhost:8080/hash
   - JSON POST:
     curl -X POST -H "Content-Type: application/json" -d '{"input":"hello"}' http://localhost:8080/hash
   - Specify algorithm:
     curl -X POST -d 'hello' "http://localhost:8080/hash?algorithm=SHA-512"

4. Example response
   {
     "algorithm": "SHA-256",
     "hash": "2cf24dba5fb0a... (hex)"
   }

## Docker
Build image:
  make docker-build

Run container:
  make docker-run
The container exposes port 8080 by default.

## Makefile targets
- make build       — mvn package
- make run         — run jar locally
- make docker-build — docker build -t spring-hash-api .
- make docker-run  — docker run -p 8080:8080 spring-hash-api
- make test        — mvn test
- make clean       — mvn clean

## Tests
Run:
  make test

## Extending
- Add additional algorithms using Java's MessageDigest or BouncyCastle for newer primitives (BLAKE2, SHA3).
- Add input validation, rate limiting, and authentication for production.

## Troubleshooting
- Port in use: stop other service or change server.port in src/main/resources/application.properties.
- Missing algorithm: ensure the algorithm name is supported by the JRE or add a provider (BouncyCastle).

## License
Example code — adapt as needed.