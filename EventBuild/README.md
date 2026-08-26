# EventBuild 🎟️

[![Java 21](https://img.shields.io/badge/Java-21-orange.svg)](https://adoptium.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.4-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Build Status](https://img.shields.io/badge/build-passing-success.svg)]()
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](https://opensource.org/licenses/MIT)

A highly scalable, monolithic backend REST API for an event management platform. Built with Java 21 and Spring Boot, it handles the core domains of event organization: venue capacity, participant registrations, ticket issuance, and user role management.

## 📋 Table of Contents
- [Overview](#overview)
- [Core Features](#core-features)
- [Architecture & Tech Stack](#architecture--tech-stack)
- [Database Schema](#database-schema)
- [Getting Started](#getting-started)
- [API Documentation](#api-documentation)
- [Business Rules Enforced](#business-rules-enforced)
- [Error Handling](#error-handling)

---

## 🎯 Overview
I built this project to demonstrate a clean, maintainable backend architecture. It focuses on enforcing strict business rules (like venue capacities and state transitions) while keeping the API contract clean and decoupled from the internal database entities using the DTO pattern.

## ✨ Core Features
- **Identity Management**: Users with distinct roles (`USER`, `ORGANIZER`, `ADMIN`).
- **Venue & Capacity Management**: Add and manage venues with hard capacity limits.
- **Event Lifecycle**: Create events, assign venues, and transition states (`DRAFT` ➡️ `PUBLISHED` ➡️ `COMPLETED`/`CANCELLED`).
- **Registration Engine**: Idempotent registration that strictly enforces venue capacities and double-booking constraints.
- **Ticketing**: Issue unique tickets for confirmed registrations.
- **Optimized Querying**: Built-in pagination and filtering across all list endpoints.

## 🏗️ Architecture & Tech Stack
The application relies on a standard layered monolithic architecture:

`Controller (REST/DTO) ➡️ Service (Business Logic) ➡️ Repository (Data Access) ➡️ JPA/Hibernate ➡️ H2 Database`

- **Core**: Java 21, Spring Boot 3.3.4
- **Web**: Spring Web (REST)
- **Data**: Spring Data JPA, Hibernate, H2 In-Memory Database
- **Validation**: Jakarta Bean Validation
- **Testing**: JUnit 5, Mockito
- **Tooling**: Maven, Lombok

## 🗄️ Database Schema
To keep the project 100% portable, it uses an **embedded H2 Database**. No external database installation is required. 

Primary tables include:
- `users`: Participant and organizer data.
- `venues`: Locations and their maximum capacities.
- `events`: Event schedules, foreign-keyed to `users` and `venues`.
- `registrations`: Link table managing user attendance.
- `tickets`: Immutable records tied to confirmed `registrations`.

## 🚀 Getting Started

### Prerequisites
- JDK 21 installed on your machine.
- (Optional) Maven installed globally. If not, you can use the provided `./mvnw` wrapper.

### 1. Build and Run
Since the project relies on an in-memory database, it starts instantly with zero external dependencies.

```bash
# Clean and package the application
./mvnw clean install

# Run the Spring Boot server
./mvnw spring-boot:run
```
The server will bind to `http://localhost:8081`.

### 2. Access the Database Console
You can view the live relational data directly in your browser:
- **URL**: `http://localhost:8081/h2-console`
- **JDBC URL**: `jdbc:h2:mem:eventbuild`
- **Username**: `sa`
- **Password**: *(leave blank)*

### 3. Run the Test Suite
```bash
./mvnw clean test
```

## 📖 API Documentation
The API is fully documented using OpenAPI/Swagger.
Once the server is running, navigate to:
👉 **[http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)**

### Quick Example: Create an Event
`POST /api/events`
```json
{
  "title": "Java Backend Workshop",
  "description": "Spring Boot workshop focusing on monolithic design.",
  "eventDate": "2026-09-20",
  "startTime": "10:00:00",
  "endTime": "13:00:00",
  "capacity": 100,
  "organizerId": 1,
  "venueId": 1
}
```

## 🛡️ Business Rules Enforced
The Service layer guarantees data integrity by enforcing the following rules:
1. **Registration Locks**: Users cannot register for `CANCELLED` or `COMPLETED` events.
2. **Idempotency**: A user cannot register twice for the same event.
3. **Capacity Constraints**: Event capacity is dynamically validated against confirmed registrations.
4. **Ticket Integrity**: Tickets can only be issued against `CONFIRMED` registrations.
5. **Referential Integrity**: Venues cannot be deleted if they have active events assigned.

## ⚠️ Error Handling
The application uses a `@RestControllerAdvice` global exception handler. Instead of returning raw stack traces, all errors (including validation failures) return a standardized JSON structure.

Example `400 Bad Request` (Validation Failure):
```json
{
  "timestamp": "2026-08-24T10:00:00",
  "status": 400,
  "error": "Validation Error",
  "message": {
    "title": "must not be blank"
  },
  "path": "/api/events"
}
```
