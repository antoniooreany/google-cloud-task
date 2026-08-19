# Google Cloud Task — Constitution

## Core Principles

### I. Spec-Driven Development (NON-NEGOTIABLE)
Every feature starts with a specification in `specs/`. No code is written before
the spec is approved. The workflow is strictly: Spec → Tests → Code → Refactor.

### II. Test-First (NON-NEGOTIABLE)
TDD mandatory: tests are written first, they must fail (Red), then implementation
makes them pass (Green), then we refactor. Red-Green-Refactor cycle is strictly enforced.

### III. No Magic Numbers
All constants must be named and declared in a central location or as class-level
constants. Hardcoded numeric or string literals in logic are forbidden.

### IV. Safe-by-Default
No empty catch blocks, no ignored exceptions, no suppressed warnings without
explicit justification in comments. Fail loudly and clearly.

### V. English Codebase
All code, comments, documentation, commit messages, and specs are written in English.
Chat and user-facing communication may be in Russian per user preference.

### VI. Simplicity (YAGNI)
Start with the simplest solution that works. Do not over-engineer. Do not add
features that are not explicitly requested. Complexity must be justified.

## Technology Stack

| Component      | Technology        | Version  |
|----------------|-------------------|----------|
| Language       | Java              | 21 LTS   |
| Build tool     | Maven             | 3.9+     |
| Test framework | JUnit Jupiter     | 5.11+    |
| SDD toolkit    | Speckit (specify) | 0.16+    |
| VCS            | Git + GitHub      | Latest   |
| CI/CD Agent    | Gemini            | Latest   |

## Development Workflow

1. **Branching**: Strict Gitflow — `main`, `develop`, `feature/*`, `fix/*`, `release/*`
2. **No direct pushes** to `main` or `develop` — all changes go through feature branches
3. **Production deploys** only from `release/*` branches after staging verification
4. **Staging always leads** production — production lags behind until release is verified
5. **Every push** syncs local and remote branches to keep Perplexity visibility current

## Quality Gates

- All tests must pass before merge
- No compiler warnings allowed
- Code review required for all PRs
- Specs must be updated if requirements change

## Governance

This constitution supersedes all other practices. Amendments require documentation,
discussion, and an updated version number below.

**Version**: 1.0.0 | **Ratified**: 2026-08-19 | **Last Amended**: 2026-08-19
