# Progress

Last updated: 2026-12-26. All stages are listed in `roadmap.md`.

## Current position
**Stage 1, Step 1.2** (`Product` and `Cart`)

### Stage 0 (finished)
- [x] JDK (Temurin 25.0.5.1 LTS), `JAVA_HOME` and the VS Code Java extensions are set up.
- [x] Skeleton generated with Spring Initializr: Maven, Spring Boot 4.2.1, Java 25. Base package: `io.github.usefulhands.shop`.
- [x] First test passed.
- [x] `Hello.java` compiled and run by hand; `pom.xml` explained.
- [x] `.env` ignored, `docs/interview.md` created, first commit pushed to the public GitHub repo.

### Step 1.1 (finished)
- [x] `Money` written as a `record` with validation, `add`, `subtract`, `multiply`; 5 `Money` tests pass.

### Now: Step 1.2, plain Java without Spring
- [ ] `Product` in `features/product`: `equals`/`hashCode` based on `id`.
- [ ] `Cart` in `features/cart`: product quantities in a `Map`, total with a stream.
- [ ] Tests for both.

## Decisions made
- **Pace:** the user already knows basic OOP (class, constructor, `this`, getters). Skip it; give larger tasks and focus on what is specific to Java and Spring.
- **Way of working:** the user writes the code and does the installations; Claude explains and reviews. Every step has a "done" criterion. The full solution is given only on request.
- **Notes:** no separate learning log. Claude writes the interview questions and answers in `docs/interview.md`.
- **Comparison:** Java is not compared with C#.
- **Maven skeleton created early:** it was planned for Stage 2, but was moved forward so that JUnit is ready and the project does not have to be migrated later. Stage 1 will still not use Spring.
- **Dependencies** are added as they are needed, learning what each one does.
- **Package name:** `io.github.usefulhands`; the reverse of the domain name (`usefulhands.github.io`), can be changed later.

## Concepts discussed
- **JDK / JRE / JVM:** JDK = development tools + JRE; JRE = standard libraries + JVM; the JVM runs bytecode. Newer JDKs have no separate `jre` folder.
- **`javac` and `java`:** `javac` turns a `.java` file into `.class` (bytecode); `java` starts the JVM.
- **Platform independence:** bytecode is platform-independent; the JVM is separate for each operating system.
- **Compile-time error / runtime error** distinction.
- **Reading a `javac` error:** file name, line number, message, and `^` for where the problem was noticed; start with the first error.
- **Stale `.class` file:** if compilation fails, the old `.class` stays, and `java` runs that old version.
- **JIT:** translates frequently executed bytecode into machine code at runtime.
- **GC (garbage collector):** part of the JVM; frees the memory of objects that are no longer reachable.
- **Naming:** packages lowercase, classes PascalCase, methods and variables camelCase, constants UPPER_SNAKE_CASE.
- **Spring Initializr:** generates the project skeleton.
- **Maven:** build and dependency management tool; downloads libraries, compiles, tests, packages.
- **`pom.xml`:** Maven's configuration file; dependencies are declared with `groupId`, `artifactId`, `version`.
- **`<parent>`:** our `pom.xml` inherits settings from the Spring Boot parent, including tested library versions; that is why our dependencies have no `<version>`.
- **`<scope>test</scope>`:** the library is used only for tests and is not packaged with the application.
- **`SNAPSHOT`:** a version still in development, not released.
- **`~/.m2/repository`:** the local repository where downloaded libraries are stored.
- **`mvn` / `mvnw`:** `mvn` runs the Maven installed on the computer; `mvnw` (Maven Wrapper) runs the version specified by the project, downloading it if needed.
- **`.gitignore`:** lists the files Git does not track; `git check-ignore -v <file>` shows which rule matches.
- **Staging area:** `git add` selects the changes for the next commit; `git commit` records them.
- **Conventional Commits:** `type: what was done`; common types are `feat`, `fix`, `docs`, `test`, `chore`.
- **Remote / push:** a remote is the address of another copy of the repo (`origin`); `git push` sends commits to it.
- **Git hash algorithm:** both sides must use the same one; our first push failed because the GitHub repo was SHA-256 and the local one SHA-1.
- **`record`:** generates the constructor, accessors, `equals`, `hashCode` and `toString`; validation goes into the compact constructor.
- **`BigDecimal`:** create it from a string, not a `double`; it is immutable, so use the returned value; `equals` also compares the scale, `compareTo` does not.
- **`assertThrows`:** takes the exception class and a lambda, so that JUnit runs the code and catches the exception.
