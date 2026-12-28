# Java + Spring learning plan: `shop-api` (long-term, backend only)

**Goal:** hand-write a store/order API with 14 features, comparable in scope to `Reception`; be able to explain every line of it and answer Java/Spring interview questions.

## Reference: `Reception`
There is no public repo named "HotelManagement"; I reviewed `UsefulHands/Reception` as the hotel project.
- **What we keep as is:** the `common` + `features` split, DTOs, Flyway, JWT, audit fields, `/api/v1`, Docker.
- **Tests:** there is only one test there; here we write tests when they teach something new, not for every feature.
- **Service size:** `ReservationService` has 825 lines and 13 dependencies; here we will keep services small and decouple them with events.
- **Boundaries:** services there access other features' repositories; here that is forbidden and will be enforced by a test (ArchUnit).
- **Entities:** no `@Data`. We will write them without Lombok first, and add it once you have learned what it generates.
- **New topics:** cache, application events, Strategy/State, `ProblemDetail`, CI.

## Way of working
- You write the code; I do not touch the project files. Small steps: concept → task → hint → you write → review.
- We do not move on to the next step until you have explained the current one to me in your own words.
- **Building on what came before:** each step introduces at most 1-3 new concepts and reuses the earlier ones; we go back to old classes and improve them with what we have just learned.
- Every stage ends with 5-10 interview questions; Claude writes the questions and answers in `docs/questions.md`.

## Versioning
- **Git:** a branch and PR per feature, Conventional Commits, `CHANGELOG.md`.
- **Release:** SemVer and tags; each stage is a release (`v0.1.0` → `v1.0.0`).
- **API:** `/api/v1` from the start; later a real `v2` endpoint with a breaking change.
- **Database:** Flyway migrations; a released file is never changed.

## Stages
0. **Setup:** JDK 25 (LTS), VS Code, Spring Initializr skeleton, Git, public GitHub repo, interview notes.
1. **Core Java, without Spring (`v0.1`):** OOP, `equals/hashCode`, immutability, collections, generics, exceptions, streams, `Optional`, JUnit. Output: `Money`, `Product`, `Cart`.
2. **Spring basics (`v0.2`):** Maven (in detail), IoC/DI, bean lifecycle and scope, auto-configuration, profiles. Features: **category**, **product**.
3. **REST and data (`v0.3`):** validation, error handling, OpenAPI, PostgreSQL, JPA relationships, N+1, pagination, Specification. Feature: **inventory**.
4. **Security (`v0.4`):** filter chain, JWT and refresh token, roles. Features: **auth**, **user**, **address**.
5. **Order core (`v0.5`):** transaction propagation/isolation, optimistic and pessimistic locking. Features: **cart**, **order** (State), **coupon** (Strategy).
6. **Integration (`v0.6`):** Adapter, Factory, webhook, idempotency, events, `@Async`, `@Scheduled`. Features: **payment**, **shipping**, **notification**.
7. **Cross-cutting concerns (`v0.7`):** AOP, proxies, cache, rate limiting. Features: **review**, **audit**.
8. **Production quality (`v0.8`):** Testcontainers, Actuator, metrics, logging, Dockerfile, GitHub Actions.
9. **Advanced Spring (`v0.9`):** threads and virtual threads, Redis, Kafka, API `v2`; microservices and WebFlux at concept level only.
10. **`v1.0.0`:** README, overall refactor, mock interview.

## GitHub
- I can read your public repos. `gh` is not installed on this machine; for private repos and PRs you need to install it and run `gh auth login`.
- You do the commits and pushes; that is part of the learning too.

- **Decision:** `shop-api` will be a public repo. Therefore passwords, the JWT secret and API keys never go into any commit; `.env` is in `.gitignore` from the first commit onwards.

## Editor: VS Code
- **Extensions:** Extension Pack for Java (Microsoft) and Spring Boot Extension Pack (VMware); a PostgreSQL extension at the database stage.
- **Good enough for:** code completion, debugging, JUnit tests, Maven, basic refactoring, running Spring Boot.
- **Weaker than IntelliJ in:** advanced refactoring, code inspections, Spring/JPA-specific assistance. Not a blocker for this project; since it is a Maven project, you can switch to IntelliJ whenever you want.

**Where we are now:** see the "Current position" section in `progress.md`.
