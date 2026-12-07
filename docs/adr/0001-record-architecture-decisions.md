# 1. Record architecture decisions

Date: 2026-12-07

## Status

Accepted

## Context

argo-cms-api is a rewrite of the PHP CMS behind
[argo_website](https://github.com/AlexSzczygielski/argo_website). In the PHP
project, the reasons behind design choices were spread across READMEs, TODO
files and commit messages, and some were never written down at all. When
revisiting a choice months later, it was hard to tell whether it was deliberate
or accidental.

This project is also meant to show the engineering process, not only the final
code. A reader should be able to follow *why* the system looks the way it does.

## Options considered

1. **No written record**: rely on commit messages and memory. Zero effort, but
   the reasoning is lost or buried in history.
2. **One big design document**: everything in a single file. Easy to start,
   but it grows into a wall of text and old reasoning gets overwritten.
3. **Architecture Decision Records**: one short file per decision. Small,
   append-only, easy to review in a PR.

## Decision

I will record every significant architecture decision as an Architecture
Decision Record (ADR), in the format described by
[Michael Nygard](https://cognitect.com/blog/2011/11/15/documenting-architecture-decisions),
managed with [adr-tools](https://github.com/npryce/adr-tools).

- ADRs live in `docs/adr/` (configured in `.adr-dir`) and are created with
  `adr new "Title"`, which numbers and dates them from
  [`templates/template.md`](templates/template.md).
- An ADR is written in the same pull request that implements the decision.
- Accepted ADRs are not edited later. A changed decision gets a new ADR created
  with `adr new -s <number> "Title"`, which marks the old one as superseded.
- "Significant" means a decision someone could reasonably have made
  differently: technology choices, architectural patterns, security model.

Each ADR has one of these statuses:

| Status | Meaning |
|---|---|
| **Proposed** | Written for discussion, not yet decided. |
| **Accepted** | Decided and in effect. The default for ADRs written alongside the code that implements them. |
| **Rejected** | Considered and turned down. Kept so the reasoning is not lost. |
| **Deprecated** | No longer applies, and nothing replaces it (e.g. the feature was removed). |
| **Superseded** | Replaced by a newer ADR, which is linked from the status. |

Only the status line of an accepted ADR may change later; the rest of the
record stays as it was written.

## Consequences

- The history of design reasoning lives next to the code and is reviewed in PRs.
- Writing an ADR takes some time per decision; I accept this cost.
- Contributors need `adr-tools` installed (e.g. `brew install adr-tools` or whatever packager manager one uses) to create
  ADRs the standard way; alternatively writing them by hand from the template still works.
