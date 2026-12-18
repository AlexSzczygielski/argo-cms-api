# 7. Load local sample data with a repeatable Flyway migration

Date: 2026-12-18

## Status

Accepted

## Context

I need sample data for local development that looks like real data: users, and posts with different statuses (#20).

The sample data must never reach the tests or a production database. Tests insert their own data, and the sample file empties the tables before it inserts.

It also must not get in the way of real migrations (see [ADR 6](0006-use-flyway.md)). Flyway runs all migration files in one numbered order, so a sample file that takes the next number, `V2__...`, would collide with a real `V2__...` later.

## Options considered

1. **`data.sql`**: Spring Boot runs it on start. Simple, but it is meant for projects without Flyway.
2. **Java seeder**: A Java class with `@Profile("local")` that saves sample posts when the app starts. It is more code than a few `INSERT` statements, and it would be a second way of putting data into the database, next to Flyway.
3. **Versioned Flyway file** (`V1_1__sample_posts.sql`): Uses a version between the real ones (1.1), so it does not collide with a real `V2__...`. But once it has run it cannot be edited. More sample data means more files.
4. **Repeatable Flyway file** (`R__sample_posts.sql`): Has no version, runs after all versioned migrations, and runs again whenever I edit it. It has to empty the tables first, so it does not create duplicates.

## Decision

I will load sample data with a repeatable Flyway migration, `R__sample_posts.sql`.

- The file lives in `src/local/resources/db/sample-data`, in a separate Gradle source set, `local`, which only `bootRun` uses. The built jar does not contain it.
- Flyway reads that folder (`classpath:db/sample-data`) only when the `local` profile adds it in `application-local.yaml`.
- `./gradlew bootRun` turns on the `local` profile. Nothing else does.

## Consequences

- `./gradlew bootRun` starts the app with sample posts, with no extra flags required.
- I can edit the sample data freely, and Flyway applies the new version on the next run.
- Every run of the file empties `posts` and `users`, so anything I create by hand locally is lost when the file changes.
- Even if production was started with the `local` profile by mistake, nothing would break. `build.gradle` declares a separate `local` source set for the sample file and adds it only to the `bootRun` classpath. `bootJar` packages only the `main` source set, so the jar has no `db/sample-data` folder for Flyway to find.
- A Gradle check, `checkJarHasOnlyMigrations`, runs in every `./gradlew build`, including CI. It fails the build if the jar contains anything under `db/` other than `db/migration`, so moving the sample file into `src/main` by mistake is caught.
- This relies on production running the built jar, which is how production should run anyway. `./gradlew bootRun` is a development command: it builds the app from source and starts Docker Compose, so production must never use it.
- When a migration changes the schema, I have to update the sample file myself. Nothing checks it automatically, so a mismatch only shows up when I run the app locally.
