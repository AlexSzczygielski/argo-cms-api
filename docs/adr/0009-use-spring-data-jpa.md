# 9. Use Spring Data JPA

Date: 2026-12-20

## Status

Accepted

## Context

Issue #21 adds the first entity, `Post`, and the first repository, so I need to choose how the Java code reads and writes to the database (#21).

Flyway already owns the schema (see [ADR 6](0006-use-flyway.md)). Whatever I choose only maps tables to Java and runs queries; it **must not create or change tables** itself.

## Options considered

1. **Spring Data JDBC**: Simpler and more predictable than JPA: every repository call runs its query right away, and an entity can be a `record`. It has no lazy loading and no dirty checking, so less happens in the background, but it also offers fewer features.
2. **Spring Data JPA**: Built on JPA, a specification, with Hibernate as the library that does the work. Spring Data writes the repository code for me. It is the most common choice in Spring projects, but has more hidden behaviour, such as lazy loading and dirty checking.
3. **Plain JDBC with `JdbcTemplate`**: I write every SQL query and map every row by hand. Full control, but much more code, and more room for mistakes.

## Decision

I will use Spring Data JPA, with Hibernate.

Hibernate only checks the mapping: `spring.jpa.hibernate.ddl-auto` is set to `validate`. It never changes the schema; that is Flyway's responsibility.

## Consequences

- If an entity does not match its table, the app fails at startup.
- Entities must be implemented as normal classes, not records, because Hibernate needs a no-argument constructor and non-final fields that it sets after creating the object.
- Entities from different features refer to each other by id, not by object (`Post` has `Long authorId`, not `User author`), so no entity leaves its feature (see [ADR 8](0008-group-packages-by-feature.md)).
- Tests can insert their data with `JdbcTemplate`, so they check the JPA mapping without relying on it to prepare the data.
