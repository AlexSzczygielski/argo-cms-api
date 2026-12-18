# 6. Use Flyway

Date: 2026-12-17

## Status

Accepted

## Context

The database schema will change over time as new features need new tables and columns (#19).

The original PHP project ([argo_website](https://github.com/AlexSzczygielski/argo_website)) changed its tables with `ALTER` statements run by hand, so nothing recorded which changes had been run on which database.

I need a way to create and change the schema that works the same on every database, and that records which changes each database already has.

## Options considered

1. **Hibernate `ddl-auto=update`**: Hibernate changes the tables to match my Java classes when the app starts. No SQL to write, but it guesses: a renamed field becomes a new empty column, old columns are never removed, and there is no history of what changed.
2. **Flyway**: I write the SQL myself in numbered files (`V1__...sql`, `V2__...sql`) that live in git. Flyway records every file it has run in a `flyway_schema_history` table and runs only the new ones.

## Decision

I will use Flyway with plain SQL migrations in `src/main/resources/db/migration`.

## Consequences

- The schema is versioned in git, and the migrations show how it grew.
- A migration that has already run is never edited. Flyway checks a checksum of each file and refuses to start if one changed, so every change goes in a new migration.
- I add tables and columns when a feature needs them, not up front.
- Tests run all migrations on real PostgreSQL (see [ADR 5](0005-use-docker-compose-and-testcontainers-for-postgresql.md)), so a broken migration fails the build.
