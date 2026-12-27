# Progress

Last updated: 2026-12-28. All stages are listed in `roadmap.md`.

## Current position
**Stage 2, Step 2.5** (connect products to categories)

### Stage 0 (finished)
- [x] JDK (Temurin 25.0.5.1 LTS), `JAVA_HOME` and the VS Code Java extensions are set up.
- [x] Skeleton generated with Spring Initializr: Maven, Spring Boot 4.2.1, Java 25. Base package: `io.github.usefulhands.shop`.
- [x] First test passed.
- [x] `Hello.java` compiled and run by hand; `pom.xml` explained.
- [x] `.env` ignored, `docs/questions.md` created, first commit pushed to the public GitHub repo.

### Step 1.1 (finished)
- [x] `Money` written as a `record` with validation, `add`, `subtract`, `multiply`; 5 `Money` tests pass.

### Step 1.2 (finished)
- [x] `Product` (identity by `id`) and `Cart` (`Map` + stream total) written, reviewed and tested; 17 tests pass in total.

### Step 1.3 (finished)
- [x] Use `1000L` in the `Product` equality tests; check `quantityOf` in `sameProductAdd`.
- [x] `changePrice` rejects a different currency, with a test.
- [x] `ProductRepository`, `InMemoryProductRepository`, `ProductNotFoundException`, `ProductService` (`getById`, `search`) written, reviewed and tested; 25 tests pass in total.
- [x] The user explained when "not found" is an error and who decides it.

### Release `v0.1.0` (finished)
- [x] Stage 1 interview questions answered and written to `questions.md`.
- [x] `v0.1.0` tagged and pushed. Its `pom.xml` still says `0.0.1-SNAPSHOT`; the tag is left as it is.
- [x] `develop` is at `0.2.0-SNAPSHOT`.

### Step 2.1 (finished)
- [x] `ProductService` (`@Service`) and `InMemoryProductRepository` (`@Repository`) are beans; `ProductWiringTest` shows that Spring connects them; 26 tests pass in total.
- [x] Removed `@Repository` for a moment, read the "required a bean" error and explained it.

### Step 2.2 (finished)
- [x] `sameRepositoryEveryTime` written with `assertSame`; `@Scope("prototype")` tried, and the user explained that there were two repositories.
- [x] Lifecycle prints seen in order: constructor, `@PostConstruct`, `@PreDestroy`.
- [x] Experiments removed, 27 tests pass, committed.

### Step 2.3 (finished)
- [x] Condition report (`--debug`) read; the user explained the `JmxAutoConfiguration` entry.
- [x] `SampleProductLoader` (`CommandLineRunner`, `@Profile("dev")`) and `SampleProductLoaderTest` (`@ActiveProfiles("dev")`) written; 28 tests pass in total.
- [x] The test checks the result size and the product name; the user explained why `ProductWiringTest` does not see the sample products (different profile, so a separate container with its own repository).

### Step 2.4 (finished)
- [x] `category` package written by the user (`Category`, `CategoryRepository`, `InMemoryCategoryRepository`, `CategoryNotFoundException`, `CategoryService` with `create` and `getById`) and reviewed; the 28 existing tests still pass.
- [x] Review fixes done (`private final` fields, `@Override`).
- [x] `CategoryTest` and `CategoryServiceTest` written by the user and reviewed; 42 tests pass in total.
- [x] The user explained why the unique name rule is in `CategoryService` and not in `Category`: it concerns many categories, not one.
- [x] Category feature committed.
- [x] `InMemoryProductRepository` uses `ConcurrentSkipListMap`; `findById(null)` throws `IllegalArgumentException`, with a test; 43 tests pass in total.

### Now: Step 2.5, connect products to categories
- [x] Thread-safe repository committed.
- [x] Test renamed to `throwsExceptionForNullId`.
- [x] `Product` has a required `categoryId` (not `final`: the user decided that a product can move to another category; the method comes when it is needed); 45 tests pass in total.
- [x] Review fix: same `categoryId` for both products in `differentIdSameProductNotEquals`; commit.
- [x] `ProductRepository.nextId()` and `ProductService.create(name, price, categoryId)` written with tests; `ProductService` uses `CategoryService`, not `CategoryRepository`; 48 tests pass in total.
- [x] `ProductService.create` committed.
- [x] `SampleProductLoader` creates its data through the services; a new test checks that `ProductA` belongs to an existing category; 49 tests pass in total.
- [ ] **Resume here:** commit the loader change.
- [ ] The user explains why `ProductService` uses `CategoryService` and not `CategoryRepository`.

### Small fixes to pick up along the way
- [x] `InMemoryCategoryRepository.findById(null)` throws `IllegalArgumentException`.
- [ ] A `ProductService.create` test for a `null` category id.
- [x] The missing category test also checks that nothing was saved.
- [x] `lastId` in `InMemoryProductRepository` is `final`; null check for `categoryService` in `ProductService`.
- [ ] Clearer test names and `@BeforeEach` in `ProductServiceTest`.

### Next
- [ ] Step 2.6, Maven in detail (the last open topic of Stage 2): lifecycle phases, `dependency:tree`, running the packaged jar.
- [ ] Stage 2 interview questions and release `v0.2.0`.



## Decisions made
- **Pace:** the user already knows basic OOP (class, constructor, `this`, getters). Skip it; give larger tasks and focus on what is specific to Java and Spring.
- **Review fixes:** small fixes do not hold up a step; they go on a list and are done when a later step touches the same code. Only real bugs that block the step are fixed at once.
- **Way of working:** the user writes the code and does the installations; Claude explains and reviews. Every step has a "done" criterion. The full solution is given only on request.
- **Repetitive code:** when a piece of code teaches the user nothing new, they may ask for it; Claude then gives the full code in the chat without pushing back. Tasks should focus on what is new.
- **Notes:** no separate learning log. Claude writes the interview questions and answers in `docs/questions.md`, and adds the questions the user asks during a step right away, without waiting for the end of the stage.
- **Comparison:** Java is not compared with C#.
- **Maven skeleton created early:** it was planned for Stage 2, but was moved forward so that JUnit is ready and the project does not have to be migrated later. Stage 1 will still not use Spring.
- **Dependencies** are added as they are needed, learning what each one does.
- **Package name:** `io.github.usefulhands`; the reverse of the domain name (`usefulhands.github.io`), can be changed later.
- **Package layout:** feature packages sit directly under the base package (`product`, `cart`), without a `features` folder.
- **Branches:** daily work is on `develop`.
- **Product currency is fixed:** `changePrice` must keep the currency; otherwise `Cart.total()` fails later. Orders will store their own copy of the price.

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
- **Maven:** build and dependency management tool; downloads libraries, compiles, tests, packages. It does not replace the JDK: it uses the JDK compiler and the JVM in the right order with the right classpath, and Maven itself runs on the JVM.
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
- **`equals` / `hashCode`:** override both, using the same fields; a `HashMap` finds a key by `hashCode` first, then `equals`.
- **`==` on objects:** compares references; `Long` values from -128 to 127 are cached, so `==` can seem to work.
- **Streams:** `map` converts each element, `reduce` combines them into one value.
- **`@ParameterizedTest`:** runs the same test with several values.
- **`Optional<T>`:** a return type that says "there may be no result"; the caller has to handle the empty case, for example with `orElseThrow`.
- **Unchecked exception:** extends `RuntimeException`; callers are not forced to catch it or declare it with `throws`.
- **Constructor injection:** a class receives its dependencies through the constructor, typed as an interface, instead of creating them itself.
- **Interface / `implements`:** the interface lists which methods exist; a class that `implements` it writes their bodies and chooses how the data is stored.
- **`List.equals`:** compares size, order and each element with `equals`, whatever the list implementation is; arrays do not override `equals`, so they need `assertArrayEquals`.
- **Dependency inversion / dependency injection:** inversion is the principle (depend on an interface, not on a concrete class); injection is the technique (receive the object from outside, here through the constructor into a `final` field). In Stage 2 the Spring container will do the injection (IoC).
- **SemVer:** `MAJOR.MINOR.PATCH`: breaking change, new feature, bug fix; `0.x` means the API is not stable yet.
- **Git tag:** a permanent name for one commit; we use it to mark a release, for example `v0.1.0`.
- **Spring container (`ApplicationContext`):** creates the objects of the application and connects them.
- **Bean:** an object that is created and managed by the Spring container.
- **Component scan:** Spring looks for classes marked with `@Component`, `@Service` or `@Repository` in the package of `ShopApiApplication` and below, and makes beans from them.
- **Bean scope:** `singleton` (the default) means one object per container, shared by everyone; `prototype` means a new object each time the bean is requested.
- **Singleton beans and state:** many threads use the same object at once, so do not keep request-specific data in its fields.
- **Bean lifecycle:** constructor (with its dependencies), `@PostConstruct`, use, `@PreDestroy` when the container closes; Spring does not call `@PreDestroy` on prototype beans.
- **State shared between tests:** a repository made with `new` in the test method starts empty; a Spring bean is shared, because Spring reuses the same container for `@SpringBootTest` classes with the same configuration.
- **`@Autowired`:** marks where Spring should inject a bean; it can be used in any number of Spring-managed classes. It is not needed on a single constructor; test classes need it on their fields.
- **`assertSame`:** checks that two references point to the same object (`==`); its failure message shows both objects, unlike `assertTrue(a == b)`.
- **Auto-configuration:** Spring Boot creates common beans by itself when their conditions hold, for example when a library is on the classpath; our own bean usually replaces the default one.
- **Profile:** a named environment such as `dev`; a bean marked with `@Profile("dev")` is created only when that profile is active.
- **`CommandLineRunner`:** a bean whose `run` method Spring Boot calls once, after the container is ready.
- **Condition report (`--debug`):** shows which auto-configurations were applied (positive) or skipped (negative) and why; all conditions of an entry must hold. A negative match is not an error.
- **`application.properties`:** settings of the running application, for example `spring.jmx.enabled=true`; `pom.xml` is for the build and the libraries.
- **Profile-specific settings:** `application-dev.properties` is read only when `dev` is active and overrides `application.properties`. If only values differ, use properties; if the existence or behaviour of a bean differs, use `@Profile`.
- **Varargs (`String... args`):** the caller can pass any number of values; inside the method it is an array.
- **`AtomicLong`:** a counter that is safe when many threads use it at once; `incrementAndGet()` increases and returns the value as one step, while `id++` on a field is three steps (read, add, write), so two threads can get the same id.
- **What should not be a bean:** objects that hold data, such as `Product` and `Category`; there are many of them, each with its own values, and our code creates them with `new`. Beans are the objects that do the work, such as services and repositories.
- **`ConcurrentHashMap`:** a `Map` that many threads can safely use at once; `HashMap` and `LinkedHashMap` are not safe for that. It does not keep insertion order and does not accept `null` keys or values.
- **Atomic calls, not atomic sequences:** each single call on a `ConcurrentHashMap` is atomic, but "check, then save" is two calls, so another thread can get in between. For the unique category name, a database unique constraint will close this gap in Stage 3.
- **Ordered and thread-safe maps:** the JDK has no concurrent `LinkedHashMap`. `Collections.synchronizedMap(new LinkedHashMap<>())` keeps insertion order with one lock for all calls (lock it yourself while iterating); `ConcurrentSkipListMap` keeps the entries sorted by key.
- **What service methods return:** create and update return the resulting object, get returns the object or throws, list returns a `List` (empty if there is nothing), delete returns `void`. HTTP methods and status codes belong to the controller (Stage 3), not to the service.
- **Stack trace:** the first line shows the exception type and message, the `at ...` lines show the calls, with the line that threw it on top. Find the first line from our own package; if there is a `Caused by`, the last one is usually the real cause.
- **Layers:** the controller speaks HTTP, the service applies the business rules and throws when one is broken, the repository only stores and finds data and returns `Optional` when there may be no result. Each layer calls only the one below it.
- **Where to validate:** the DTO check (Stage 3: `@NotBlank` with `@Valid`) gives the API user a clear 400 answer; the check in the constructor of `Category` protects the object whoever creates it. The layers in between do not repeat the check.
- **Where to filter:** finding data belongs to the repository, so that a database can return only the matching rows; the service decides the rules (for example, a blank keyword gives an empty list). `ProductService.search` still filters in the service; move it to the repository in Stage 3 at the latest.
- **`@BeforeEach`:** a method JUnit runs before every test method; use it for setup that all tests share. JUnit also creates a new object of the test class for each test, so fields are not shared between tests.
- **Functional interface:** an interface with one abstract method; a lambda is an implementation of it, and the type is decided by where the lambda is used. `Supplier` takes nothing and returns a value, `Consumer` takes a value and returns nothing, `Function` takes one and returns one, `Predicate` takes one and returns a `boolean`. `assertThrows` takes JUnit's `Executable`: no parameter, no result.
- **`null` keys:** `LinkedHashMap.get(null)` returns `null`, but `ConcurrentSkipListMap` and `ConcurrentHashMap` throw `NullPointerException`; the same `Map` interface can behave differently.
- **Reference by id:** `Product` stores `Long categoryId`, not a `Category` object. The business rule (a product must have a category) is separate from the code dependency (the `Product` class does not use the `Category` class).
