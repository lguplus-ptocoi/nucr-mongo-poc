# Development Guide for nucr_poc

This document provides essential information for developers working on the `nucr_poc` project.

## Build and Configuration

### Prerequisites
- **Java 21**: The project is configured to use Java 21 toolchains.
- **Internal Nexus Repository**: The project requires access to an internal Nexus repository for dependencies and Spring Boot plugins.
  - Default URL: `http://172.23.15.43:8080/repository/ngup-public/`
  - This is configured in both `settings.gradle` (for plugin management) and `build.gradle` (for project dependencies).
  - You can override this URL by providing the `nexusUrl` property (e.g., `./gradlew build -PnexusUrl=...`).

### Building the Project
- **Configuration Cache**: Gradle configuration cache is enabled in `gradle.properties` for faster builds.

Use the Gradle wrapper to build the project:
```bash
./gradlew build
```
To skip tests:
```bash
./gradlew build -x test
```

## Testing

### Running Tests
To run all tests:
```bash
./gradlew test
```

To run a specific test:
- Java: `./gradlew test --tests com.lguplus.ncube.nucr_poc.NucrPocApplicationTests`
- Groovy (Spock): `./gradlew test --tests com.lguplus.ncube.nucr_poc.SampleSpec`

### Adding New Tests
- **Java (JUnit 5)**: Place tests in `src/test/java`.
- **Groovy (Spock)**: Place tests in `src/test/groovy`.
- Use JUnit 5 and AssertJ/JUnit assertions for Java.
- Use Spock Framework for Groovy tests.
- Use `@SpringBootTest` for integration tests that require the full application context.

**Example Spock Test:**
```groovy
package com.lguplus.ncube.nucr_poc

import spock.lang.Specification
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class SampleSpec extends Specification {

    def "context loads"() {
        expect:
        true
    }

    def "data driven test example"() {
        expect:
        Math.max(a, b) == c

        where:
        a | b | c
        1 | 3 | 3
        7 | 4 | 7
        0 | 0 | 0
    }
}
```

## Additional Development Information

### Tech Stack Details
- **Spring Boot 4.0.6**: This project uses a custom version of Spring Boot.
- **Data Store**: MongoDB (via `spring-boot-starter-data-mongodb`).
- **Groovy & Spock**: Main testing framework is Spock (Groovy).
- **Lombok**: Extensively used. Ensure your IDE supports it and annotation processing is enabled.
- **DevTools**: `spring-boot-devtools` is included for improved development experience.

### Code Style
- Follow standard Spring Boot and Java coding conventions.
- 4-space indentation.
- Prefer constructor injection for Spring beans.
- Use Lombok for boilerplate (getters, setters, constructors, builders).

### Configuration
- Application properties are located in `src/main/resources/application.yaml`.
