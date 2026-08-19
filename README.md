# Google Cloud Task

Java 21 project following **Spec-Driven Development (SDD)** and **Gitflow**.

## Prerequisites

- Java 21+ (OpenJDK / Temurin)
- Maven 3.9+

## Quick Start

```bash
# Build and run tests
mvn clean verify

# Run the application
mvn exec:java -Dexec.mainClass="com.google.cloud.task.App"
# or
java -jar target/google-cloud-task-1.0.0-SNAPSHOT.jar
```

## Project Structure

```
src/main/java/       — Application source code
src/test/java/       — Unit and integration tests
specs/               — SDD specifications (read before coding!)
prepared_docs/       — Reference documentation
```

## Branching Strategy (Gitflow)

| Branch        | Purpose                          |
|---------------|----------------------------------|
| `main`        | Production-ready releases        |
| `develop`     | Integration branch               |
| `feature/*`   | New features                     |
| `fix/*`       | Bug fixes                        |
| `release/*`   | Release preparation              |

> **Rule:** Never push directly to `main` or `develop`. Always use feature branches and PRs.

## Specs

All features begin with a specification in `specs/`. Read
[v1.0.0-project-init.md](specs/v1.0.0-project-init.md) for the foundational decisions.
