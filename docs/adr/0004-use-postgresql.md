# 4. Use PostgreSQL

Date: 2026-12-17

## Status

Accepted

## Context

This API needs a relational database for posts, users and their history (#18).

The original PHP project ([argo_website](https://github.com/AlexSzczygielski/argo_website)) uses MySQL. This project is a rewrite and does not replace the live site, so I don't need to stay compatible with its database or migrate its data.

I also want to pick one that is worth learning for Java backend jobs.

## Options considered

1. **MySQL**: Same as the PHP site, and very widely used. Its time zone and JSON support is weaker compared to Postgres.
2. **PostgreSQL**: Very common in Java and Spring projects. Has good types for what I need, like `timestamptz` and `jsonb`.

## Decision

I will use PostgreSQL. It is the common choice for Java backends, it has the types I want to use, and I want to learn it.

## Consequences

- I can store timestamps with time zone (`timestamptz`) and query JSON data (`jsonb`).
- Local development runs PostgreSQL in Docker Compose, and tests need a PostgreSQL database too (see [ADR 5](0005-use-docker-compose-and-testcontainers-for-postgresql.md)).
