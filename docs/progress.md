# Progress

Last updated: 2026-12-29. All stages are listed in `roadmap.md`.

## Current position
**Stage 3, step 3.10: pagination**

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

### Step 2.5 (finished)
- [x] Thread-safe repository committed.
- [x] Test renamed to `throwsExceptionForNullId`.
- [x] `Product` has a required `categoryId` (not `final`: the user decided that a product can move to another category; the method comes when it is needed); 45 tests pass in total.
- [x] Review fix: same `categoryId` for both products in `differentIdSameProductNotEquals`; commit.
- [x] `ProductRepository.nextId()` and `ProductService.create(name, price, categoryId)` written with tests; `ProductService` uses `CategoryService`, not `CategoryRepository`; 48 tests pass in total.
- [x] `ProductService.create` committed.
- [x] `SampleProductLoader` creates its data through the services; a new test checks that `ProductA` belongs to an existing category; 49 tests pass in total.
- [x] Loader change committed.
- [x] The user explained why `ProductService` uses `CategoryService` and not `CategoryRepository`: the rules are in the service, so using the repository would mean writing the same rule again.
- [x] Review quiz on Stages 1 and 2 (8 questions). To revisit in the Stage 2 interview questions: `compareTo` ignores the scale, one singleton bean is shared by many threads, "check, then save" is not atomic.

### Step 2.6 (finished)
- [x] Lifecycle order predicted correctly; jar packaged and started with the `dev` profile.
- [x] `dependency:tree` read; the user explained why `spring-context` is in the packaged jar and `junit` is not (its scope is `test`).

### Small fixes to pick up along the way
- [x] `InMemoryCategoryRepository.findById(null)` throws `IllegalArgumentException`.
- [x] The missing category test also checks that nothing was saved.
- [x] `lastId` in `InMemoryProductRepository` is `final`; null check for `categoryService` in `ProductService`.

### Next
- [x] Stage 2 interview questions answered (7 questions) and reviewed; `questions.md` updated.
- [x] `v0.2.0` tagged, but the tag points at the same commit as `v0.1.0` (`develop` was not merged into `main`, and `CHANGELOG.md` has no `0.2.0` section). The user decided to leave it. For `v0.3.0`: merge first, check the version on `main`, then tag; add the Stage 2 changes to the changelog too.
- [x] `develop` is at `0.3.0-SNAPSHOT`.
- [x] Step 3.1: `ProductController.getById` and `ProductResponse` written by the user; `GET /api/v1/products/1` returns JSON, `/999` returns 500.
- [x] Review fix: `productService` in `ProductController` is `private final`; committed.
- [x] The user explained why a missing product is 404 and not 500.
- [x] Step 3.2: `NotFoundException` and `GlobalExceptionHandler` written by the user; `/products/999` returns 404 with a `ProblemDetail`.
- [x] Review fix: the `IllegalArgumentException` handler is removed; committed.
- [x] Step 3.3: `POST /api/v1/products` written by the user (`CreateProductRequest`, `@Valid`, 201 with `Location`); a blank name gives 400, a missing category 404.
- [x] Review fix: `@Digits` on `amount`; 0.001 now gives 400.
- [x] Remove the unused imports in `ProductController`; rename `handleIllegalArgument` to `handleNotFound`; commit step 3.3.
- [x] Step 3.4: `GlobalExceptionHandler` extends `ResponseEntityExceptionHandler`; a validation error lists the wrong fields in `errors`; checked with curl: validation, broken JSON and a wrong id type give 400, a missing product 404, all as `ProblemDetail`.
- [x] Step 3.4 committed; broken JSON has no `errors` because no object was created, so `@Valid` never ran (explained by Claude; the user then applied it correctly to `"amount": "abc"`).
- [x] The idea of the user: a value of the wrong type also names its field. `handleHttpMessageNotReadable` is overridden (Claude wrote it on request); the existing tests still pass.
- [x] The wrong type change is committed.
- [x] Step 3.5: `GET /api/v1/products?keyword=...` written by the user; the filtering is in `ProductRepository.findByNameContaining`, the blank keyword rule stays in the service; checked with curl (match, no match and blank give 200, no `keyword` gives 400); 49 tests pass.
- [x] Review fixes of step 3.5 done and committed; the user explained that an empty list is a correct answer to a search.
- [x] PostgreSQL 18.7 installed (on drive `D:`); the `shop` user and the `shop` database are created and the connection works in `psql`.
- [x] Step 3.6: the application connects to PostgreSQL (`spring-boot-starter-jdbc`, driver with `runtime` scope, password from `.env`); checked with a query at startup; 49 tests pass; committed.
- [x] The temporary `PostgresConnectionCheck` is deleted.
- [x] Step 3.7: Flyway creates the `category` and `product` tables (`V1`, written by the user); a unique index on the product name was removed, because products may share a name; 49 tests pass; committed.
- [x] Step 3.8: `Category` is stored in PostgreSQL with Spring Data JPA (`findByNameIgnoreCase`); `InMemoryCategoryRepository` is a fake in `src/test`; `SampleProductLoader` finds or creates its categories; 49 tests pass twice in a row and the table keeps two categories.
- [x] Step 3.8 committed.
- [x] Review quiz on steps 3.1 to 3.8 (8 questions): 1, 4, 6 and 7 right; 3 and 8 partly; 2 (`ResponseEntity`) and 5 (`@Override` and `@ExceptionHandler` were swapped) wrong. The four are in `questions.md`.
- [x] Follow-up questions: `@ExceptionHandler` for our own exception and 500 for an uncaught database error are right; 204 (`ResponseEntity.noContent()` or `@ResponseStatus`) was explained, to be used in the delete endpoint.
- [x] Second review, asked for by the user: what each dependency does and who does what (Spring Framework, Spring Boot, Spring Data JPA, Hibernate, JPA, JDBC). To revisit: Spring Boot, not Hibernate, reads `application.properties` and creates the `DataSource`; JPA and Spring Data JPA are not the same thing.
- [x] Step 3.9, part 1: `Money` is `@Embeddable`, `Product` is an entity (written by the user).
- [x] Step 3.9, parts 2 and 3: `Product` is stored in PostgreSQL (`findByNameContainingIgnoreCase`), the in-memory repository is a fake in `src/test`, `SampleProductLoader` creates its products only once, `ProductWiringTest` rolls back its data; 48 tests pass twice in a row and the tables do not change.
- [x] A product added with `POST` is still found after a restart (checked by the user with curl).
- [x] Step 3.10, part 1: `search(keyword, pageable)` returns `Page<Product>` in the repository, the service and the fake; 48 tests pass twice in a row.
- [x] Step 3.10, part 2: `GET /products?keyword=...&page=...&size=...` returns `PageResponse<ProductResponse>`; checked with curl (first, last and too high page, blank keyword); 48 tests pass.
- [x] Unused imports removed; step 3.10 committed. The sort error fix still has to be committed.
- [x] An unknown sort field gives 400 with `Unknown field: ...` (`@ExceptionHandler` for `PropertyReferenceException`, code given by Claude on request); checked by the user with curl.
- [ ] **Resume here:** step 3.11, category endpoints written by the user alone as practice: `POST /api/v1/categories` (201), `GET /{id}` (200 or 404); a name that is taken gives 409 through our own `ConflictException`.
- [ ] Later: a separate database for the tests; they use the development database now.



## Decisions made
- **Pace:** the user already knows basic OOP (class, constructor, `this`, getters). Skip it; give larger tasks and focus on what is specific to Java and Spring.
- **Review fixes:** small fixes do not hold up a step; they go on a list and are done when a later step touches the same code. Only real bugs that block the step are fixed at once.
- **Way of working:** the user writes the code and does the installations; Claude explains and reviews. Every step has a "done" criterion. The full solution is given only on request.
- **Repetitive code:** when a piece of code teaches the user nothing new, they may ask for it; Claude then gives the full code in the chat without pushing back. Tasks should focus on what is new.
- **Tests:** the user knows the basics of testing, so tests are no longer part of every task. We write one only when it teaches something new (for example `MockMvc`, Mockito, Testcontainers, concurrency); the open test tasks from Stage 2 were dropped.
- **Notes:** no separate learning log. Claude writes the interview questions and answers in `docs/questions.md`, and adds the questions the user asks during a step right away, without waiting for the end of the stage.
- **Comparison:** Java is not compared with C#.
- **Maven skeleton created early:** it was planned for Stage 2, but was moved forward so that JUnit is ready and the project does not have to be migrated later. Stage 1 will still not use Spring.
- **Dependencies** are added as they are needed, learning what each one does.
- **Package name:** `io.github.usefulhands`; the reverse of the domain name (`usefulhands.github.io`), can be changed later.
- **Package layout:** feature packages sit directly under the base package (`product`, `cart`), without a `features` folder.
- **Branches:** daily work is on `develop`.
- **Product currency is fixed:** `changePrice` must keep the currency; otherwise `Cart.total()` fails later. Orders will store their own copy of the price.
- **Database on the computer:** PostgreSQL is installed directly on Windows, without Docker, to keep the setup light; the user already knows the idea of Docker. We look at Docker again when Testcontainers and the Dockerfile come (Stage 8). AWS RDS was discussed and not chosen for development.

## Concepts discussed
- **JDK / JRE / JVM:** JDK = development tools + JRE; JRE = standard libraries + JVM; the JVM runs bytecode. Newer JDKs have no separate `jre` folder.
- **`javac` and `java`:** `javac` turns a `.java` file into `.class` (bytecode); `java` starts the JVM.
- **Platform independence:** bytecode is platform-independent; the JVM is separate for each operating system.
- **Compile-time error / runtime error** distinction.
- **Reading a `javac` error:** file name, line number, message, and `^` for where the problem was noticed; start with the first error.
- **Stale `.class` file:** if compilation fails, the old `.class` stays, and `java` runs that old version.
- **JIT:** translates frequently executed bytecode into machine code at runtime.
- **GC (garbage collector):** part of the JVM; frees the memory of objects that are no longer reachable.
- **Naming:** packages lowercase, classes PascalCase, methods and variables camelCase, constants UPPER_SNAKE_CASE. A field that holds a bean is usually named after its type: `ProductService productService`. Controller methods have no fixed standard; we use the same names as the service (`getById`, `search`, `create`, `update`, `delete`). Spring matches requests by the annotation, not by the method name.
- **Spring Initializr:** generates the project skeleton.
- **Maven:** build and dependency management tool; downloads libraries, compiles, tests, packages. It does not replace the JDK: it uses the JDK compiler and the JVM in the right order with the right classpath, and Maven itself runs on the JVM.
- **`pom.xml`:** Maven's configuration file; dependencies are declared with `groupId`, `artifactId`, `version`.
- **`<parent>`:** our `pom.xml` inherits settings from the Spring Boot parent, including tested library versions; that is why our dependencies have no `<version>`.
- **Starter:** a dependency with almost no code of its own; it brings a group of libraries that work together, for example `spring-boot-starter-webmvc` brings Spring MVC, Tomcat and Jackson.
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
- **When beans are created:** singleton beans are created at startup by default, dependencies first; `@Lazy` delays a bean until it is first needed.
- **Stack and heap:** each thread has its own stack, which holds parameters and local variables; objects and their fields are on the heap, which all threads share. A local variable can still point to a shared object, so that object must be immutable or thread-safe.
- **Bean lifecycle:** constructor (with its dependencies), `@PostConstruct`, use, `@PreDestroy` when the container closes; Spring does not call `@PreDestroy` on prototype beans.
- **State shared between tests:** a repository made with `new` in the test method starts empty; a Spring bean is shared, because Spring reuses the same container for `@SpringBootTest` classes with the same configuration.
- **`@Autowired`:** marks where Spring should inject a bean; it can be used in any number of Spring-managed classes. It is not needed on a single constructor; test classes need it on their fields.
- **`assertSame`:** checks that two references point to the same object (`==`); its failure message shows both objects, unlike `assertTrue(a == b)`.
- **Auto-configuration:** Spring Boot creates common beans by itself when their conditions hold, for example when a library is on the classpath; our own bean usually replaces the default one.
- **`@ConditionalOnMissingBean`:** the condition that makes auto-configuration step back when we have defined our own bean of that type.
- **Two beans of the same type:** defining them is allowed; startup fails when a constructor asks for one and Spring cannot choose. `@Primary` marks the default one, `@Qualifier("name")` picks one by name.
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
- **`synchronized`:** only one thread at a time can run a method or block that uses the same lock. It works inside one JVM, so it cannot protect data shared by several copies of the application.
- **Lost update:** two threads read the same value, both add to it and write, so one change is lost. `map.put(k, map.get(k) + 1)` has this problem even on a `ConcurrentHashMap`; `map.merge(k, 1, Integer::sum)` does it in one atomic call.
- **Ordered and thread-safe maps:** the JDK has no concurrent `LinkedHashMap`. `Collections.synchronizedMap(new LinkedHashMap<>())` keeps insertion order with one lock for all calls (lock it yourself while iterating); `ConcurrentSkipListMap` keeps the entries sorted by key.
- **What service methods return:** create and update return the resulting object, get returns the object or throws, list returns a `List` (empty if there is nothing), delete returns `void`. HTTP methods and status codes belong to the controller (Stage 3), not to the service.
- **Stack trace:** the first line shows the exception type and message, the `at ...` lines show the calls, with the line that threw it on top. Find the first line from our own package; if there is a `Caused by`, the last one is usually the real cause.
- **Layers:** the controller speaks HTTP, the service applies the business rules and throws when one is broken, the repository only stores and finds data and returns `Optional` when there may be no result. Each layer calls only the one below it.
- **Writing a service method:** signature first (parameters = what the caller knows, return type = what the caller needs), then: find or throw, check the rules, create or change the object, save, return.
- **Where a piece of code belongs:** HTTP or JSON: controller; a rule one object can check with its own data: that object; a rule that needs other data: service; storing and finding: repository.
- **Where to validate:** the DTO check (Stage 3: `@NotBlank` with `@Valid`) gives the API user a clear 400 answer; the check in the constructor of `Category` protects the object whoever creates it. The layers in between do not repeat the check.
- **Where to filter:** finding data belongs to the repository, so that a database can return only the matching rows; the service decides the rules (for example, a blank keyword gives an empty list). `ProductService.search` still filters in the service; move it to the repository in Stage 3 at the latest.
- **`@BeforeEach`:** a method JUnit runs before every test method; use it for setup that all tests share. JUnit also creates a new object of the test class for each test, so fields are not shared between tests.
- **Functional interface:** an interface with one abstract method; a lambda is an implementation of it, and the type is decided by where the lambda is used. `Supplier` takes nothing and returns a value, `Consumer` takes a value and returns nothing, `Function` takes one and returns one, `Predicate` takes one and returns a `boolean`. `assertThrows` takes JUnit's `Executable`: no parameter, no result.
- **`null` keys:** `LinkedHashMap.get(null)` returns `null`, but `ConcurrentSkipListMap` and `ConcurrentHashMap` throw `NullPointerException`; the same `Map` interface can behave differently.
- **Reference by id:** `Product` stores `Long categoryId`, not a `Category` object. The business rule (a product must have a category) is separate from the code dependency (the `Product` class does not use the `Category` class).
- **Maven lifecycle:** ordered phases (`validate`, `compile`, `test`, `package`, `verify`, `install`, `deploy`); running one also runs the ones before it. `clean` belongs to a separate lifecycle and deletes `target`. The work in a phase is done by plugins, for example `surefire` runs the tests.
- **`validate` phase:** checks that the project definition is correct and complete; it does not check our Java code or our business rules.
- **Build time / run time:** Maven builds the jar by following `pom.xml`; when the jar runs, `SpringApplication.run` creates the container and the beans.
- **Annotation:** a mark on code that does nothing by itself; some tool reads it: the compiler (`@Override`), JUnit (`@Test`) or Spring at startup (`@Service`). Spring turns a marked class into a bean definition first, then creates the object from it by reflection.
- **Executable jar:** `spring-boot-maven-plugin` repackages the jar with all libraries inside, so `java -jar` is enough to run it; the plain jar is kept as `.jar.original`.
- **Inside the executable jar:** our classes (`BOOT-INF/classes`), the libraries (`BOOT-INF/lib`), a small launcher and `MANIFEST.MF`, which tells the JVM where to start. Beans are not in the jar; they are created in memory at every start.
- **Maven phase / goal:** a phase (`package`) runs all phases before it; a goal (`dependency:tree`) is one task of one plugin. Maven also works without Spring.
- **Library / framework:** our code calls a library; a framework calls our code (inversion of control). Spring is a framework: it is not a separate program, it runs in the same JVM process as our code and starts only when `SpringApplication.run` is called.
- **When the application exits:** the JVM stops when no non-daemon thread is left. Without a web server our application ends right after `run`; that is not an error.
- **Transitive dependency:** a library we did not declare, brought by one that we did; Maven reads the `pom.xml` of each library too. `dependency:tree` shows who brought what.
- **Spring / Spring Framework / Spring Boot:** Spring Framework is the core (container, DI, MVC, transactions); Spring Boot is built on it and adds auto-configuration, starters, an embedded server and the executable jar; "Spring" can mean the framework or the whole family (Data, Security, ...). The package name shows the source: `org.springframework.boot...` is Boot.
- **Annotation retention:** how long an annotation is kept. `SOURCE`: only in the `.java` file, the compiler drops it (`@Override`); `CLASS` (the default): written to the `.class` file but not visible to reflection; `RUNTIME`: written to the `.class` file and readable by reflection while the program runs (`@Service`, `@Test`). The bytecode holds only the mark, not extra code.
- **API:** the agreed way one piece of software uses another: what can be called, with which input, and what comes back. The public methods of a class or library are an API too; a web API is used over HTTP.
- **REST:** an architectural style for web APIs, not a library or a protocol. Resources have addresses (`/products/1`), the HTTP method says what to do, the status code gives the result, and the server keeps no client session between requests (stateless).
- **HTTP / JSON / REST:** HTTP is the protocol (methods, addresses, headers, status codes, body); JSON is a data format for the body; REST is a style that says how to use them. The `Content-Type` header says which format the body has, `Accept` says which format the client wants.
- **Tomcat:** the web server (servlet container): listens on port 8080, reads the HTTP request, gives it to a thread and sends the response back. Spring Boot runs it inside our JVM process (embedded).
- **Spring MVC:** the web part of Spring Framework. Its `DispatcherServlet` receives every request from Tomcat, finds the matching controller method, prepares its parameters and has the result converted to JSON (by the Jackson library).
- **MVC:** Model (data), View (what is shown), Controller (handles the request). In a REST API there is no HTML page; the JSON takes the place of the view.
- **`ResponseEntity<T>`:** Spring's wrapper for a whole HTTP response: status code, headers and body. Returning the DTO directly gives 200; use `ResponseEntity` when the method must choose the status or add headers.
- **`@RestControllerAdvice` / `@ExceptionHandler`:** a bean that handles the exceptions of all controllers in one place; each `@ExceptionHandler` method handles one exception type and its subclasses.
- **`ProblemDetail`:** Spring's class for the standard JSON error format (RFC 9457): `type`, `title`, `status`, `detail`, `instance`.
- **Handlers also match the cause:** if no `@ExceptionHandler` fits the exception itself, Spring looks at its cause. `/products/abc` reached our `IllegalArgumentException` handler this way, because the cause was a `NumberFormatException`.
- **`@RequestBody`:** Spring converts the JSON body of the request into a Java object, here `CreateProductRequest`.
- **Bean Validation:** rules written as annotations on the fields (`@NotBlank`, `@NotNull`, `@Positive`); `@Valid` on the parameter makes Spring check them before the method runs, and a broken rule gives 400. It needs `spring-boot-starter-validation`.
- **201 Created and `Location`:** the answer to a successful create; the `Location` header holds the address of the new resource. `@ResponseStatus(HttpStatus.CREATED)` on the method is a shorter way to return 201, but it does not add the header.
- **`ResponseEntityExceptionHandler`:** Spring's base class that already turns the exceptions of Spring MVC into `ProblemDetail` answers; we extend it and override only the method we want to change.
- **`MethodArgumentNotValidException`:** thrown when `@Valid` on a `@RequestBody` fails; `getFieldErrors()` gives the field name and message of each broken rule.
- **`ex.getBody()` returns a reference:** it is the same `ProblemDetail` object that the exception holds, not a copy, so a field added with `setProperty` is also in the answer that `super.handleMethodArgumentNotValid` sends.
- **`@Override` or `@ExceptionHandler` in the handler class:** override the method for exceptions that `ResponseEntityExceptionHandler` already handles; use `@ExceptionHandler` for our own exceptions. A second `@ExceptionHandler` for the same type stops the startup with an "ambiguous" error.
- **`getCause()`:** the original exception inside another one. Spring wraps the error of Jackson (`InvalidFormatException`) in `HttpMessageNotReadableException`; `getPath()` of the cause gives the field.
- **Pattern matching for `instanceof`:** `if (x instanceof Type t)` checks the type and declares `t`, so no cast is needed.
- **`@RequestParam`:** reads a value after the `?` in the address; the parameter name must match. A missing required parameter gives 400, an empty one (`?keyword=`) is an empty string and reaches the method.
- **404 or an empty list:** `/products/999` names one resource that does not exist, so 404; `/products?keyword=x` names the list, which exists and may be empty, so 200. A 4xx is an expected case for the server, but still tells the client that the request could not be fulfilled.
- **204 No Content:** success without a body, usual for delete. A `void` method alone gives 200; use `@ResponseStatus(HttpStatus.NO_CONTENT)` or `ResponseEntity.noContent().build()`.
- **409 Conflict:** the request is well formed but does not fit the current state of the data, for example a name that is already taken.
- **JDBC and driver:** JDBC is the standard Java API for talking to a relational database; the driver (`org.postgresql`) implements it for one database. We need the driver only at run time, so its scope is `runtime`.
- **`DataSource` and connection pool:** Spring Boot creates a `DataSource` bean from the `spring.datasource` settings. It keeps opened connections (HikariCP) and lends them out, because opening a new one for every query is slow.
- **`.env` and `spring.config.import`:** `optional:file:.env[.properties]` makes Spring Boot read `.env` as a properties file; `${DB_PASSWORD}` then takes the value from there, so the password is never committed.
- **Flyway migration:** a numbered SQL file (`V1__...sql`) in `db/migration`. Flyway runs the new ones in order at startup and records them with a checksum in `flyway_schema_history`; a file that has run must not change, a correction is a new file.
- **Database constraints:** `PRIMARY KEY`, `NOT NULL`, `UNIQUE`, `REFERENCES` (foreign key), `CHECK`. The database applies them whoever writes the data, also when two requests come at the same moment.
- **JPA / Hibernate / Spring Data JPA:** JPA is the standard for storing Java objects in tables, Hibernate implements it and writes the SQL, Spring Data JPA writes the repository classes for us.
- **`@Entity`:** a class whose objects are rows of a table. It needs an `@Id` and a constructor without parameters (may be `protected`), which Hibernate uses when it reads a row; the fields cannot be `final`.
- **`@GeneratedValue(strategy = GenerationType.IDENTITY)`:** the database gives the id at the `INSERT`, so the id is `null` until the object is saved.
- **`Repository<Entity, Id>`:** an empty Spring Data interface; extending it asks Spring to create the implementation. The type parameters give the entity and the type of its id. `JpaRepository` is a child of it with many ready methods.
- **Who reads the annotation:** Spring (`@Service`, `@GetMapping`), Hibernate (`@Entity`, `@Id`), Hibernate Validator (`@NotBlank`), JUnit (`@Test`), the compiler (`@Override`). The import shows the owner. Spring manages beans, Hibernate manages entities.
- **Dialect:** the part of Hibernate that knows the SQL of one database. At startup Hibernate asks the JDBC connection which database it is and chooses the dialect (`PostgreSQLDialect`) by itself; the driver is chosen from the URL (`jdbc:postgresql:`).
- **Derived query:** Spring Data reads the method name (`findByNameIgnoreCase`) at startup and writes the query. The field must exist in the entity, otherwise the application does not start; `@Query` is for queries that do not fit a name.
- **`EntityManager`:** the main interface of JPA (save, find, delete); Hibernate implements it and the generated repositories call it. JPA stands for Java (now Jakarta) Persistence API, JDBC for Java Database Connectivity.
- **Fake:** a simple working implementation used only in tests, for example an in-memory repository.
- **Limit of a fake:** it does not run the real SQL. The case-sensitive `findByName` query passed the fake, which used `equalsIgnoreCase`; only a test against the real database can catch this.
- **Gaps in ids:** a failed `INSERT` still uses up a number of the identity counter, so ids are unique but not always consecutive.
- **`@Transactional` on a test:** Spring rolls the transaction back after the test, so the rows it wrote do not stay in the database.
- **`save` with an id:** Spring Data inserts when the id is `null` and updates when it is set. With `@GeneratedValue`, saving a new object with an id chosen by us fails (`StaleObjectStateException`), because no such row exists.
- **`Optional` as a query result:** it promises at most one row; two rows give `NonUniqueResultException`. Use it only for unique fields, otherwise return a `List`.
- **`Pageable` / `Page`:** `Pageable` is the question (which page, how many rows, which order; `PageRequest.of(0, 20)` creates one), `Page` is the answer (the rows and the total count). Page numbers start at 0. Spring Data runs `LIMIT`/`OFFSET` and usually a second `count` query.
- **Paging needs an order:** without `ORDER BY` the database may return the rows in any order, so a row can appear on two pages or on none. Always sort by a unique field, for example `id`.
- **`Page.map`:** converts the rows of a page and keeps the page information.
- **A page after the last one** is 200 with an empty list, not 404: the list exists, it only has no rows there.
- **500 means that nobody caught the exception:** `ResponseEntityExceptionHandler` knows only the exceptions of Spring MVC; for others, also from Spring Data, we write an `@ExceptionHandler`.
- **`@Embeddable`:** a value object without its own id or table; its fields become columns of the table of its owner (`Money` gives `amount` and `currency`). Hibernate also accepts records here.
- **Method reference:** `ProductResponse::from` is a short way to write `p -> ProductResponse.from(p)`.
- **`Locale.ROOT` with `toLowerCase`:** without it the result depends on the language of the computer (in Turkish `"I"` becomes `"ı"`).
- **Jackson:** the library that converts JSON to Java objects (deserialization) and back (serialization). It looks at the Java type of each record field to decide how to read the JSON value: `"TRY"` becomes a `Currency`, `149.90` a `BigDecimal`.
- **`HttpMessageConverter`:** the Spring MVC interface between the HTTP body and Java objects; Spring picks one by the `Content-Type` header and the parameter type. The JSON one uses Jackson. No fitting converter gives 415; JSON that cannot be converted gives 400 (`HttpMessageNotReadableException`), before `@Valid` runs.
- **Options of the parameter annotations:** `@PathVariable` has `name` and `required`; `@RequestBody` has only `required`; `@RequestParam` and `@RequestHeader` have `name`, `required` and `defaultValue`. `required` is `true` by default, and a `defaultValue` makes the parameter optional.
