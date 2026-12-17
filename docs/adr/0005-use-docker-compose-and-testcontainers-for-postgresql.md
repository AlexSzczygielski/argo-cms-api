# 5. Use Docker Compose and Testcontainers for PostgreSQL

Date: 2026-12-17

## Status

Accepted

## Context

The app needs a PostgreSQL database wherever it runs. This decision covers two of those places: running the app locally, and running the tests, both on my Mac and in CI on GitHub (#18).

`compose.yaml` already starts PostgreSQL for local development. The database name, user and password are in a `.env` file.

The tests also need a database, but CI has no database running, and tests should not depend on data in my local one.

## Options considered

For running the app locally:

1. **Connection settings in `application.yaml`**: The URL, user and password are written in the config, with values read from `.env`. Simple, but I have to start the database with `docker compose up` before running the app. The same values **also live in two places**, and Spring does not read `.env` by itself.
2. **Spring Boot Docker Compose support**: When I run the app, Spring Boot runs `docker compose up` for me and reads the connection details from the running container. No connection settings in `application.yaml`.

For tests:

1. **H2 in-memory database**: Fast and needs no Docker, but **it is not PostgreSQL**. It has its own SQL dialect and lacks types like `jsonb`, so some of my SQL would not run on it.
2. **The local Compose database**: Uses the real database, but CI does not have it, and tests would share data with my local work.
3. **Testcontainers**: Starts a fresh PostgreSQL container for the test run and removes it afterwards. Needs Docker, some extra dependencies and test configuration, and the container takes a few seconds to start.

## Decision

I will use Spring Boot Docker Compose support for running the app locally, and Testcontainers for tests.

Tests share one container through `TestcontainersConfiguration`, and `@ServiceConnection` gives Spring Boot the connection details. The test container uses the same PostgreSQL image as `compose.yaml`.

## Consequences

- `./gradlew bootRun` starts the database by itself, and `application.yaml` has no connection settings.
- `.env` is the single source of truth for the database name, user and password. Compose reads it, and Spring Boot gets the values from the container.
- Tests run against real PostgreSQL, the same version I develop on.
- The Docker image tag is written in two places, `compose.yaml` and `TestcontainersConfiguration`. `ComposeImageSyncTest` fails the build if they are different.
- The first test run is slower, because Docker has to download the image.
