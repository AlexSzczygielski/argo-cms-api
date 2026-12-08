# argo-cms-api

[![Build](https://github.com/AlexSzczygielski/argo-cms-api/actions/workflows/build.yaml/badge.svg)](https://github.com/AlexSzczygielski/argo-cms-api/actions/workflows/build.yaml)

REST API for a content management system, built with Spring Boot.

It is a rewrite of the custom PHP CMS behind [argo_website](https://github.com/AlexSzczygielski/argo_website), the website of SKR Argo AGH, the AGH University regatta club.

> Project is currently in early development phase. Progress is tracked in [milestones](https://github.com/AlexSzczygielski/argo-cms-api/milestones) and the [changelog](CHANGELOG.md).

## Tech stack

- Java 25
- Spring Boot 4.2 (Web MVC, Security, Validation, Actuator)
- Gradle

## Getting started

Requirements: JDK 25.

```bash
./gradlew build     # compile and run tests
./gradlew bootRun   # start the app on http://localhost:8080
```

## Architecture decisions

Significant decisions are recorded as [Architecture Decision Records](docs/adr/).

## License

[MIT](LICENSE)
