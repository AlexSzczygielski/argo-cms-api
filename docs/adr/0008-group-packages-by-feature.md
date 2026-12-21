# 8. Group packages by feature

Date: 2026-12-19

## Status

Accepted

## Context

So far all classes are in the root package. Issue #21 adds the first controller, service and repository, so now is the time to choose a package structure, before the code grows (#21).

The code follows the usual Spring layers: a controller handles HTTP, a service holds the logic, and a repository talks to the database. The question is how to group these classes into packages.

## Options considered

1. **Package by layer**: `controller/`, `service/`, `repository/`, `entity/`. The most common layout in tutorials. One feature is spread over several packages, and every class has to be `public` so the other layers can use it.
2. **Package by feature**: `post/`, `user/`, each with its own controller, service and repository. Everything about one feature is in one place, and classes used only inside a feature can be package-private.
3. **Modular monolith with Spring Modulith**: Package by feature, plus a library that tests the rules between features. Useful in big projects, but more than this project needs now.

## Decision

I will group packages by feature, with singular names as in Java convention (`post`, `user`). Inside each feature the layers stay the same: controller → service → repository.

A feature's service is `public`, and other features use the feature only through it. Its repository is package-private. Controllers can be package-private too, because only Spring calls them.

## Consequences

- If code in one feature uses the repository of a different feature (for example, `user` code calling `PostRepository`), the build fails with a compile error. So one feature can reach another feature's data only through that feature's service.
- Everything about one feature is in one package.
- If I need stricter rules between features later, I can add Spring Modulith on top of this layout without moving packages.
