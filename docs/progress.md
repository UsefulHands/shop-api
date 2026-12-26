# Progress

Last updated: 2026-12-26. All stages are listed in `roadmap.md`.

## Current position
**Stage 0, Step 0.3** (Git and interview notes)

### Done
- [x] JDK installed: Temurin 25.0.5.1 LTS; `java` and `javac` work.
- [x] `JAVA_HOME` set: `D:\Java\jdk-25\`
- [x] Skeleton generated with Spring Initializr: Maven, Spring Boot 4.2.1, Java 25, no extra dependencies. Base package: `io.github.usefulhands.shop`.
- [x] First test passed (1 test, 0 failures).

### Step 0.2 (finished)
- [x] Check whether Extension Pack for Java is installed in VS Code.
- [x] `Hello.java` exercise (from Step 0.1): in a separate `java-playground` folder, compile and run it by hand with `javac` and `java`, then delete a semicolon and read the error.
- [x] Answer in your own words: what is `pom.xml` for?

### Now: Step 0.3
- [x] Add `.env` to `.gitignore` (before the first commit).
- [x] Create `docs/interview.md`.
- [x] `git init`.
- [x] Rename the branch to `main`.
- [ ] First commit, public GitHub repo, push.

Then Stage 1: plain Java without Spring, first class `Money`.

## Decisions made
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
