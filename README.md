# Employee Service

Backend technical assessment developed with Java 17 and Spring Boot 3.

## Overview

This project provides a REST API to manage employees, including:
- Get all employees with pagination
- Get employee by ID
- Create one or many employees
- Partially update employee information
- Logical delete employee
- Search employees by name

## Architecture

This solution follows a lightweight hexagonal architecture:
- `domain`: business concepts and exceptions
- `application`: use cases and ports
- `infrastructure`: controllers, persistence adapters, JPA and OpenAPI config
- `shared`: DTOs and mappers

## Technical Notes

Although the exercise mentions Spring Boot 2.7.x or Quarkus, this implementation uses Spring Boot 3 with Java 17 as a modernized alternative while preserving the requested functional scope.


## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- MySQL
- Bean Validation
- OpenAPI / Swagger
- JUnit 5 / Mockito
- Actuator

## Profiles

### mysql
Default profile for local development.

## Run

### MySQL
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Build
```bash
mvn clean package
```

## Test
```bash
mvn test
```

## Swagger
- `/swagger-ui.html`

## Actuator
- `/actuator/health`

