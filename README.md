# Tasty Trove

Tasty Trove is a Java 17 Spring Boot console application that suggests a cuisine-specific dish based on the user's selected recipe style and ingredient base.

## GitHub Metadata

- Suggested repository description: `Java 17 Spring Boot console app for suggesting cuisine-specific dishes by recipe and ingredient selection.`
- Suggested topics: `java`, `java-17`, `spring-boot`, `spring`, `maven`, `dependency-injection`, `junit5`, `oop`, `console-application`, `recipe-app`, `food-tech`, `learning-project`, `portfolio-project`

## Tech Stack

- Java 17
- Maven
- Spring Boot
- Spring component scanning
- JUnit 5

## Project Overview

The application models a simple recipe-suggestion flow:

- `NorthIndian`, `SouthIndian`, and `Chinese` implement the `Recipe` interface.
- `Lentils`, `Rice`, and `Wheat` implement the `Ingredients` interface.
- `TastyTroveWorkflow` manages console interaction and validation.
- The selected recipe bean maps the chosen ingredient type to one cuisine-specific dish suggestion.

## Current Flow

1. The application starts in `TastyTroveApplication`.
2. Spring Boot starts a non-web application context and loads the recipe and ingredient beans.
3. The user enters their name.
4. The user selects a cuisine style.
5. The user selects an ingredient base.
6. The app prints one matching dish suggestion and its ingredient list.

## Flow Diagram

```mermaid
flowchart TD
    A["Start: TastyTroveApplication.main()"] --> B["Start Spring Boot non-web context"]
    B --> C["Prompt for user name"]
    C --> D["Prompt for cuisine"]
    D --> E["Prompt for ingredient base"]
    E --> F["Load selected recipe bean"]
    F --> G["Map ingredient to cuisine-specific dish"]
    G --> H["Print suggested dish and ingredients"]
```

## How To Run

```bash
mvn test
mvn package
java -jar target/tasty-trove-0.0.1-SNAPSHOT.jar
```

If you prefer the Maven Wrapper, use `mvnw.cmd` on Windows or `./mvnw` on Unix-like systems.

## Sample Output

```text
Welcome to Tasty Trove Application
Enter your name?
Select Recipe:
1. North Indian
2. South Indian
3. Chinese
Select Ingredient:
1. Lentils
2. Rice
3. Wheat
Hello user Bipin, here is your suggested dish:
You can make Idli using the following ingredients:
1. Rice
2. Salt
3. Black Gram
```

## Known Limitations

- The application is console-based and does not expose a REST API.
- It returns one suggestion per run instead of supporting repeated searches in the same session.
- Recipe and ingredient data are hardcoded in memory.

## Why This Repo Exists

This repository is intended as a learning and portfolio project that shows:

- Spring Boot startup for console apps
- interface-based design
- component scanning and dependency injection
- menu-driven console workflow handling
- automated tests for bean wiring and user flow
