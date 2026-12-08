# 2. Use Java 25

Date: 2026-12-07

## Status

Accepted

## Context

I need to choose a Java version for this project. The Spring course I learned on used Java 21.

LTS (long-term support) versions get updates for years, so they are the usual choice for real projects. The current LTS versions are 17, 21 and 25. Spring Initializr offers Java 17, 21, 25 and 27 for Spring Boot 4.2.

This is a fresh project without any legacy code, so there is no reason to worry about backwards compatibility or migrating anything.

## Options considered

1. **Java 17**: Older LTS, still common in companies. Misses the features added in 21 and 25.
2. **Java 21**: Commonly used in the industry, and I already know it from the course. Older LTS, so less support time left.
3. **Java 25**: Current LTS, with the newest features and the longest support ahead. Fewer companies use it yet.
4. **Java 27**: Newest version, but not LTS, so it is supported only for a short time.

## Decision

I will use Java 25. It is the current LTS, and because the project starts from scratch, choosing the newest LTS costs nothing.

## Consequences

- The project gets the newest language features and the longest support of the LTS options.
- Many companies still use 17 or 21, so I need to know which features are new in 25.
- Some libraries and tools may support Java 25 later than older versions.
- CI has to set up Java 25 (#5).
