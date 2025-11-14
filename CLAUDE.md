# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Spring Boot 3.5.7 RESTful API using Java 21, Gradle 8.14.3, and Lombok for reducing boilerplate code.

**Package:** `com.example.tester_api` (underscores, not hyphens - Java package naming constraint)

## Build & Development Commands

### Build
```bash
./gradlew build          # Compile, run tests, create JAR
./gradlew clean build    # Clean build from scratch
```

### Run Application
```bash
./gradlew bootRun        # Start Spring Boot application on http://localhost:8080
```

### Testing
```bash
./gradlew test           # Run all tests
./gradlew test --tests HelloWorldControllerTest  # Run single test class
./gradlew test --tests HelloWorldControllerTest.testHelloEndpoint  # Run single test method
```

### Other Useful Commands
```bash
./gradlew tasks          # List all available tasks
./gradlew dependencies   # Show dependency tree
./gradlew bootJar        # Create executable JAR
```

## Architecture & Code Structure

### Layered Architecture (MVC-Style)

```
src/main/java/com/example/tester_api/
├── TesterApiApplication.java         # @SpringBootApplication entry point
├── controllers/                      # REST API endpoints (@RestController)
│   └── HelloWorldController.java    # POST /hello endpoint
└── model/                            # DTOs and domain objects (using Lombok)
    └── Hello.java                    # Response model with @Data, @AllArgsConstructor, @NoArgsConstructor
```

**Key Patterns:**
- **Dependency Injection:** Spring Boot IoC container manages all beans
- **DTOs with Lombok:** Use `@Data`, `@AllArgsConstructor`, `@NoArgsConstructor` for POJOs
- **REST Controllers:** Methods return POJOs, Jackson auto-serializes to JSON
- **Convention over Configuration:** Relies on Spring Boot defaults

### Adding New Endpoints

1. Create controller in `controllers/` with `@RestController`
2. Create model/DTO in `model/` with Lombok annotations
3. Spring auto-discovers via component scanning

## Important Configuration

### Java Toolchain Setup

**Critical:** This project uses Java 21 (LTS), but you may have Java 25 installed. Gradle requires Java 21 for its daemon to avoid compilation errors.

The [gradle.properties](gradle.properties) file explicitly sets:
```properties
org.gradle.java.home=/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home
```

**If you encounter `Unsupported class file major version` errors:**
1. Ensure Java 21 is installed: `brew install openjdk@21`
2. Stop Gradle daemon: `./gradlew --stop`
3. Rebuild: `./gradlew clean build`

### Application Configuration

[src/main/resources/application.properties](src/main/resources/application.properties):
- Currently minimal - only sets `spring.application.name=tester-api`
- Uses Spring Boot defaults: embedded Tomcat on port 8080
- Add properties here for database, logging, etc.

## API Testing

Bruno HTTP client tests are in [bruno/Java Test API/](bruno/Java Test API/).

**Note:** Ensure Bruno test HTTP methods match controller annotations (e.g., `@PostMapping` requires POST, not GET).

## Current API Endpoints

- **POST /hello** → Returns `{"message": "Hello, World!"}`
  - Controller: [HelloWorldController.java:7](src/main/java/com/example/tester_api/controllers/HelloWorldController.java#L7)
  - Model: [Hello.java](src/main/java/com/example/tester_api/model/Hello.java)

## Dependencies

Defined in [build.gradle](build.gradle):
- `spring-boot-starter-web` - REST API support
- `lombok` - Boilerplate reduction (getters, setters, constructors)
- `spring-boot-starter-test` - JUnit 5, Mockito, Spring Test
