# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added

- PostgreSQL database: Docker Compose for local development, Testcontainers for tests
- Database migrations with Flyway: `users` and `posts` tables
- Sample users and posts for local development: a repeatable Flyway migration (`R__sample_posts.sql`), loaded when the app runs with `./gradlew bootRun`
- `GET /api/posts`: list of published posts, newest first, with paging (`page` and `size`)

## [0.0.0] - 2026-12-08

### Added

- Spring Boot 4.2 project skeleton (Java 25, Gradle)
- Architecture Decision Records managed with adr-tools
- README and changelog
- Issue and pull request templates, contributing guide
- CI: build and tests on every pull request
- CI: pull request titles checked against Conventional Commits
- Code formatting with Spotless (google-java-format), enforced in the build

[Unreleased]: https://github.com/AlexSzczygielski/argo-cms-api/compare/v0.0.0...HEAD
[0.0.0]: https://github.com/AlexSzczygielski/argo-cms-api/releases/tag/v0.0.0
