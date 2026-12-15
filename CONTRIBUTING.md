# Contributing

## Workflow

1. Every change starts with an issue.
2. Create a branch from `main`: `<type>/<issue>-<short-name>`, e.g. `feat/12-list-posts`.
3. Open a pull request with `Closes #<issue>` in the description.
4. Merge with **squash and merge** once CI is green. The PR title becomes the commit message on `main`.

## Test first

Write tests before the code. It is advised to follow the Red-Green-Refactor strategy:

1. **Red:** write a test for the new feature, describing how the app should act.
2. **Green:** write a solution that passes.
3. **Refactor:** clean up the code.

## Commit messages and PR titles

PR titles follow [Conventional Commits](https://www.conventionalcommits.org/): `<type>(<optional scope>): <description>`

- **Types:** `feat`, `fix`, `docs`, `test`, `refactor`, `style`, `perf`, `build`, `ci`, `chore`, `revert`
- **Scopes:** `posts`, `auth`, `users`, `gallery`, `audit`, `db`, `adr`
- Use imperative mood, lowercase, no period: `feat(posts): add submit endpoint`
- Add `!` for breaking API changes: `feat(posts)!: rename date field`

## Before opening a pull request

- [ ] Code formatted: `./gradlew spotlessApply`
- [ ] Tests added or updated, and `./gradlew build` passes
- [ ] `CHANGELOG.md` updated under `[Unreleased]` (if the change matters to a reader)
- [ ] ADR added for significant decisions: `adr new "Title"` (see [ADR 0001](docs/adr/0001-record-architecture-decisions.md))
