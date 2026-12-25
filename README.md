# argo-cms-api

[![Build](https://github.com/AlexSzczygielski/argo-cms-api/actions/workflows/build.yaml/badge.svg)](https://github.com/AlexSzczygielski/argo-cms-api/actions/workflows/build.yaml)
![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white)

REST API for a content management system, built with Spring Boot.

It is a rewrite of the custom PHP CMS behind [argo_website](https://github.com/AlexSzczygielski/argo_website), the website of SKR Argo AGH, the AGH University regatta club.

> Project is currently in early development phase. Progress is tracked in [milestones](https://github.com/AlexSzczygielski/argo-cms-api/milestones) and the [changelog](CHANGELOG.md).

## Tech stack

- Java 25
- Spring Boot 4.2 (Web MVC, Data JPA, ~~Security~~, Validation, Actuator)
- PostgreSQL, with Flyway migrations
- Gradle
- Docker Compose for local development, Testcontainers for tests

## Getting started

Requirements: JDK 25 and Docker.

Copy `.env.example` to `.env` and fill in all values:

```bash
cp .env.example .env
```

Then:

```bash
./gradlew build     # compile and run tests (tests start their own PostgreSQL container)
./gradlew bootRun   # start PostgreSQL with Docker Compose and the app on http://localhost:8080
```

`bootRun` uses the `local` profile and fills the database with sample users and posts. This sample data is only for local development: tests insert their own data, and the built jar does not contain it ([ADR 7](docs/adr/0007-load-local-sample-data-with-a-repeatable-flyway-migration.md)).

## Architecture decisions

Significant decisions are recorded as [Architecture Decision Records](docs/adr/).

## License

[MIT](LICENSE)
