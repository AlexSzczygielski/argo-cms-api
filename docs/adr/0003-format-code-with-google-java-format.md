# 3. Format code with google-java-format

Date: 2026-12-08

## Status

Accepted

## Context

I want all code in this project to be formatted the same way, without thinking about it and without style discussions in PRs.

Right now the project has only two Java classes. Adding a formatter later would reformat every file in one big commit, so now is the cheapest moment (#12).

Spotless is a Gradle plugin that runs a formatter on the code and can fail the build when code is not formatted. That means CI checks it for me.

## Options considered

1. **google-java-format**: Google's style, 2-space indent, no configuration. Very widely used.
2. **Palantir Java Format**: Based on google-java-format, but with 4-space indent and nicer formatting of long lambda and stream chains.
3. **spring-javaformat**: Spring's own style with tabs. Mostly used in Spring's own projects.
4. **No formatter**: Nothing to set up, but formatting depends on my IDE settings and will drift over time.

## Decision

I will use google-java-format through Spotless. I prefer its style, it is the most widely used of the options, and it needs no configuration.

## Consequences

- `./gradlew build` fails on unformatted code, so CI enforces the format.
- Before a PR I run `./gradlew spotlessApply` to fix formatting.
- The code uses 2-space indent, which is different from IntelliJ's default. The google-java-format IntelliJ plugin keeps the IDE in line with Spotless.
- Spotless also removes trailing whitespace and adds a final newline in markdown and YAML files.
