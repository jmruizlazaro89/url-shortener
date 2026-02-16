# URL Shortener Service

## Overview

Simple service that allows:

- Shortening a long URL
- Retrieving the original URL from a short code

Built using Kotlin + Java 21 following Hexagonal Architecture.

---

## Endpoints

### Shorten URL

POST /urls

Request:
{
"url": "https://example.com"
}

Response:
{
"shortCode": "abc123"
}

---

### Retrieve Original URL

GET /urls/{shortCode}

Response:
{
"originalUrl": "https://example.com"
}

---

## Tech Stack

- Kotlin
- Java 21 (Virtual Threads)
- Spring Boot
- Gradle
- H2 In-Memory Database

---

## Run

Requires JDK 21
This app provide 2 different profiles:

- `h2`: Uses an in memory DB, ideal for development and testing in case you don't have any docker environment. This is
  the default profile.
- `redis`: Uses Redis as the database, ideal for production environments. You can use Docker to run a Redis instance
  locally.

Use SPRING_PROFILES_ACTIVE=redis or h2 to switch between profiles.
Before running the app with the `redis` profile, make sure you have a Redis instance running locally on the default
port (6379). You can start a Redis instance using Docker with the following command:
docker-compose up

Start app:

./gradlew bootRun

Run tests:

./gradlew test

---

## Notes

- Uses Virtual Threads for lightweight concurrency
- In-memory DB for simplicity or Redis for production
- Stateless design

---

## Future Improvements

- Add additional tests
- Implement contract testing
- Create a swagger file for API documentation
- Collision handling
- Expiration support
- Security enhancements
