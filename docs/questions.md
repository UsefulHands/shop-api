# Interview questions

## Stage 0: Setup

### What is the difference between the JDK, the JRE and the JVM?
They are nested. The JVM runs bytecode and manages memory with the garbage collector. The JRE is the JVM plus the standard libraries: what is needed to run a program. The JDK is the JRE plus development tools such as `javac`: what is needed to write one.

### What do `javac` and `java` do?
`javac` compiles `.java` source files into `.class` files, which contain bytecode. `java` starts the JVM, which loads and runs that bytecode.

### Why is Java called platform-independent?
The compiler produces bytecode, not machine code for one processor. The same `.class` file runs on any system that has a suitable JVM. The JVM itself is platform-specific: there is a separate build for each operating system and processor architecture.

### What is the JIT compiler?
A part of the JVM. It finds the bytecode that runs often and compiles it to machine code while the program is running, so that code gets faster.

### What is the difference between a compile-time error and a runtime error?
A compile-time error is found by `javac`, for example a missing semicolon, and no new `.class` file is produced for that code. A runtime error appears while the program is running, for example dividing an integer by zero.

### You changed the code, but the program still behaves the old way. What could be the reason?
The compilation may have failed. In that case the old `.class` file stays in place, and `java` runs that old version. Check the compiler output first.

### What are Maven and `pom.xml`?
Maven is a build and dependency management tool: it downloads libraries, compiles our code, runs the tests and packages the application. `pom.xml` is its configuration file. It holds the project's identity (`groupId`, `artifactId`, `version`), the Java version, the dependencies and the build plugins. Without Maven, we would have to download every library and pass all the paths to `javac` by hand.

### Why do the Spring Boot dependencies in our `pom.xml` have no version?
Our `pom.xml` inherits from `spring-boot-starter-parent`. Through it we get a list of library versions that were tested together, and Maven takes the versions from that list.

### What does `<scope>test</scope>` mean?
The dependency is available only when compiling and running tests. It is not packaged with the application.

### What is the difference between `mvn` and `mvnw`?
`mvn` runs the Maven installed on the computer. `mvnw` (Maven Wrapper) runs the version the project specifies and downloads it if needed, so everyone builds with the same version.

### Why are `target/` and `.env` in `.gitignore`?
For different reasons. `target/` is build output and can be produced again from the source. `.env` holds secrets such as passwords. A secret that was committed stays in the Git history even if the file is deleted later, so it must be treated as leaked and replaced.

## Stage 1: Core Java

### Why does `findById` return an `Optional`, while the service throws the exception?
For the repository, "not found" is a normal result, not an error. What it means depends on the caller: in `getById` a missing product is an error, but when creating a product, a missing id is what we want. So the repository reports the result and the service decides.

### Why does `ProductService` depend on the `ProductRepository` interface and not on `InMemoryProductRepository`?
The service only needs to know which methods exist, not where the products are stored. Because it receives the repository through its constructor, we can switch from memory to a database, or pass a simple implementation in tests, without changing the service.

### What is the difference between dependency inversion and dependency injection?
Dependency inversion is a design principle: `ProductService` depends on an abstraction (`ProductRepository`), and the concrete `InMemoryProductRepository` depends on that abstraction too, by implementing it. Dependency injection is a technique: the object a class needs is given to it from outside, instead of being created inside with `new`. We use both: the interface gives the inversion, the constructor does the injection.

### Why do we use constructor injection with a `final` field?
The service cannot be created without its repository, and `final` means the reference cannot be replaced later. The dependencies are visible in the constructor, and a test can pass its own implementation without Spring.

### Who creates and passes the dependencies?
In Stage 1 we do it by hand: `new ProductService(new InMemoryProductRepository())`. In a Spring application, the Spring container creates the objects it manages (beans) and passes them to the constructors. Handing this control over to the container is called inversion of control (IoC).

### What goes wrong if a class overrides `equals` but not `hashCode`?
A `HashMap` uses `hashCode` to find the bucket and `equals` to find the key inside it. The default `hashCode` is normally different for each object, so two equal `Product` objects would usually land in different buckets. The cart could then hold the same product twice, and a lookup with another equal object would usually fail.

### What is the difference between `==` and `equals` for `Long` values?
`==` compares references, `equals` compares the values. With `Long a = 1000L` and `Long b = 1000L`, `a.equals(b)` is `true`, while `a == b` is normally `false`. Values from -128 to 127 are cached, so for them `==` is `true` and hides the bug.

### Why is `Money` a `record` and `Product` a normal class?
`Money` is a value: two amounts are equal when all their fields are equal, and it never changes. A `record` gives exactly that. `Product` has an identity: it stays the same product when its name or price changes, so its `equals` uses only the `id` and its fields can change.

### Why do we use `BigDecimal` for money, and why create it from a string?
`double` stores numbers in binary and cannot represent most decimal fractions exactly, so `0.1 + 0.2 == 0.3` is `false`. `BigDecimal` stores decimal values exactly. `new BigDecimal(0.1)` copies the error already present in the `double`; `new BigDecimal("0.1")` is exactly 0.1.

### What do `equals` and `compareTo` return for `10.0` and `10.00` as `BigDecimal`?
`equals` returns `false`, because it also compares the scale (1 and 2 decimal places). `compareTo` returns `0`, which means "numerically equal"; it returns an `int`, not a `boolean`. The `equals` of a `record` calls the `equals` of its fields, so `Money` would have the same problem. Its compact constructor prevents this with `setScale(2, RoundingMode.HALF_UP)`: every amount has the same scale.

### What happens if we call `price.add(other)` and ignore the result?
`price` does not change, because `Money` is immutable: `add` returns a new object. To use the result we must assign it: `price = price.add(other)`. An object that is no longer reachable can be removed by the garbage collector at some later time.

### What is the difference between checked and unchecked exceptions?
Both are thrown while the program is running. For a checked exception, the compiler also requires the caller to catch it or declare it with `throws`; for an unchecked one it does not. Unchecked exceptions extend `RuntimeException` (or `Error`). A custom exception can be either: `ProductNotFoundException` is unchecked because it extends `RuntimeException`.

### When do we use a `List`, a `Set` or a `Map`?
A `List` keeps its elements in order, allows duplicates and gives access by index. A `Set` holds each element only once and is used for questions like "is it in there?". A `Map` stores key-value pairs and finds a value by its key. Searching an `ArrayList` is O(n); a lookup in a `HashSet` or `HashMap` is O(1) on average.

### What is the difference between `HashMap` and `LinkedHashMap`?
`HashMap` does not guarantee any order. `LinkedHashMap` keeps the insertion order, so our `findAll` always returns the products in the order they were first saved.

### What do `filter`, `map` and `reduce` do in a stream?
`filter` keeps the elements that match a condition: `search` keeps the products whose name contains the keyword. `map` converts each element: `Cart.total()` turns each cart line into a `Money`. `reduce` combines all elements into one value: it adds those amounts up. `filter` and `map` are intermediate operations; `reduce` is a terminal one, and nothing runs until a terminal operation is called.

### Why is `orElseThrow(...)` better than `get()` on an `Optional`?
On an empty `Optional`, `get()` throws a general `NoSuchElementException`. With `orElseThrow(...)` we choose the exception, so the error says what was not found.

### When does `orElseThrow` throw, and what does it return otherwise?
It throws only when the `Optional` is empty. If there is a value, it takes the value out and returns it, so an `Optional<Category>` becomes a `Category`. The lambda only describes how to create the exception; it runs only in the empty case.

### How does a chain such as `repository.findById(id).orElseThrow(...)` run, and what happens to the callers when it throws?
Each method is called on the object returned by the previous one, from left to right. When an exception is thrown, the current method stops at that line and returns nothing. The exception goes to the caller, which stops too, and so on until a `catch` handles it. That is why `ProductService.create` saves nothing when `categoryService.getById` throws.

### What is the difference between `Optional.of` and `Optional.ofNullable`?
`Optional.of(null)` throws a `NullPointerException`. `Optional.ofNullable(null)` returns an empty `Optional`. We use `ofNullable` in `findById` because `map.get(id)` can return `null`.

### Why does `findAll` return `List.copyOf(...)`? Does it protect the products too?
The caller gets an unmodifiable copy, so adding to or removing from it is not possible and the repository's map is safe. The copy is shallow: the list holds the same `Product` objects, so calling `rename` on one of them also changes the product in the repository.

### When are two `List` objects equal?
When they have the same size and the elements at each position are equal. The order matters, so `List.of("b", "a")` is not equal to `List.of("a", "b")`. The implementation does not matter: an `ArrayList` can be equal to a list made with `List.of`.

## Stage 2: Spring basics

### Is Spring a separate program? What is the difference between a library and a framework?
Spring is not a separate program. It is Java code inside our jar, and it runs in the same JVM process as our own classes, starting when `main` calls `SpringApplication.run`. Our code calls a library when it needs it; a framework takes over the flow and calls our code. Spring creates our objects and calls our methods, and this is called inversion of control (IoC).

### What is the difference between Spring, Spring Framework and Spring Boot?
Spring Framework is the core project: the container, dependency injection, Spring MVC and transactions. Spring Boot is built on top of it and does not replace it: it adds auto-configuration, starter dependencies with tested versions, an embedded web server and the executable jar. "Spring" alone can mean Spring Framework or the whole family, which also includes Spring Data and Spring Security. For example, `@Service` and `@Profile` come from Spring Framework, while `@SpringBootApplication` and `CommandLineRunner` come from Spring Boot.

### What is a bean, and how does Spring find our classes?
A bean is an object that the Spring container creates and manages. At startup, component scan looks in the package of the `@SpringBootApplication` class and below it for classes marked with `@Component` or an annotation based on it, such as `@Service` and `@Repository`. Being in the project is not enough: a class without such an annotation does not become a bean this way.

### Why is `@Repository` on `InMemoryProductRepository` and not on the `ProductRepository` interface?
To create a bean, Spring has to create an object, and an interface cannot be instantiated. So we mark the concrete class. `ProductService` still asks for the interface, and Spring passes the bean that implements it.

### What does "required a bean of type ... that could not be found" mean?
A class needs a dependency, but the container has no bean of that type. Common reasons are a missing annotation or a class outside the scanned packages. The application fails at startup, so we notice the problem early.


### What is the difference between `singleton` and `prototype` scope?
`singleton` is the default: the container creates one object and gives it to everyone who needs it. With `prototype`, the container creates a new object each time the bean is requested. We saw this with `assertSame`: it passed with the default scope and failed with `@Scope("prototype")`.

### Why should a singleton bean not keep request-specific data in its fields?
Many threads use the same object at once. If one request writes its data into a field, another request can read or overwrite it. Such data belongs in method parameters and local variables.

### When does Spring create a singleton bean?
By default at startup, while the container is being prepared, not when the bean is first used. Dependencies come first: `ProductService` needs a `CategoryService` in its constructor, so Spring creates `CategoryService` before it. With `@Lazy`, a bean is created when it is first needed. Prototype beans are created each time they are requested.

### Why are local variables safe when many threads use the same bean?
Each thread has its own stack, and parameters and local variables are stored there, so another thread cannot change them. The fields of an object are on the heap, which all threads share. A local variable can still point to a shared object on the heap, so that object must be immutable (such as `String`) or thread-safe.

### What are the steps in the life of a bean?
Spring calls the constructor with the dependencies, then the `@PostConstruct` method. The bean is then used, and `@PreDestroy` runs when the container closes. Spring does not call `@PreDestroy` on prototype beans.

### When do we need `@Autowired`?
It marks where Spring should inject a bean. A class with a single constructor does not need it, because Spring uses that constructor anyway. Our test classes need it on their fields.

### Why are `Product` and `Category` not beans?
They hold data: there are many of them, each with its own values, and our code creates them with `new`. Beans are the objects that do the work, such as services and repositories.

### What does an annotation such as `@Service` do, and when is it read?
By itself it does nothing; it is a mark stored in the `.class` file. When the application starts, component scan finds the marked classes and Spring records a bean definition for each one: which class, which scope. Then it calls the constructor by reflection, passes the dependencies and keeps the object in the `ApplicationContext`. Other annotations have other readers: the compiler reads `@Override`, JUnit reads `@Test`.

### Are annotations in the bytecode?
It depends on their retention. `SOURCE` annotations such as `@Override` are dropped by the compiler. `CLASS` (the default) keeps them in the `.class` file, but reflection cannot see them. `RUNTIME` annotations such as `@Service` and `@Test` are in the `.class` file and can be read by reflection while the program runs. The compiler writes only the mark, not extra code; the behaviour comes from the tool that reads it. `javap -v` shows them under `RuntimeVisibleAnnotations`.

### What is auto-configuration?
Spring Boot creates common beans by itself when their conditions hold, for example when a library is on the classpath. If we define our own bean, it usually replaces the default one. Running with `--debug` prints the condition report, which shows what was applied or skipped and why. A negative match there is not an error.

### What happens if there are two beans of the same type?
If one is ours and the other would come from auto-configuration, there is usually no conflict: the auto-configured one has `@ConditionalOnMissingBean`, so it is not created. If both are ours, both are created, and startup fails when a constructor asks for a single one and Spring cannot choose ("required a single bean, but 2 were found"). `@Primary` marks the default one, and `@Qualifier("name")` picks one by name.

### When do we use `@Profile`, and when `application-dev.properties`?
If only values differ between environments, use a profile-specific properties file: it is read when `dev` is active and overrides `application.properties`. If the existence or behaviour of a bean differs, use `@Profile`. Our `SampleProductLoader` exists only in `dev`, so it uses `@Profile("dev")`.

### What is a `CommandLineRunner`?
A bean whose `run` method Spring Boot calls once at startup, after the container is ready. We use it to load the sample products.

### What is the difference between `application.properties` and `pom.xml`?
`application.properties` holds settings of the running application. `pom.xml` is for the build: the libraries, the plugins and the Java version.

### Can one Spring test see data saved by another?
Yes. Spring reuses the same container for `@SpringBootTest` classes with the same configuration, so they share the singleton repository. A different active profile means a separate container: that is why `ProductWiringTest` does not see the sample products. A repository created with `new` in the test method always starts empty.

### Why use `assertSame(a, b)` instead of `assertTrue(a == b)`?
Both check that the two references point to the same object. When `assertSame` fails, its message shows both objects; `assertTrue` only says that it expected `true`.

### Why use `AtomicLong` for ids instead of `id++` on a field?
`id++` is three steps: read, add, write. Two threads can read the same value and get the same id. `incrementAndGet()` increases and returns the value as one step.

### What is the difference between `HashMap` and `ConcurrentHashMap`?
Many threads can safely use a `ConcurrentHashMap` at once; a `HashMap` is not safe for that. `ConcurrentHashMap` does not accept `null` keys or values. Neither of them keeps the insertion order.

### With a `ConcurrentHashMap`, is "check, then save" safe?
No. Each single call is atomic, but these are two calls, and another thread can get in between. Two requests could both see that a category name is free and both save it. A unique constraint in the database closes this gap. `synchronized` on the method would also work, but only while a single copy of the application is running: each JVM has its own lock.

### What is a lost update?
Two threads read the same value, for example 5, both add 1 and both write 6: one increase is lost. `map.put(k, map.get(k) + 1)` can do this even on a `ConcurrentHashMap`, because it is two calls. `map.merge(k, 1, Integer::sum)` reads and writes in one atomic call.

### Which map is both ordered and thread-safe?
`ConcurrentSkipListMap` keeps its entries sorted by key. For insertion order, there is `Collections.synchronizedMap(new LinkedHashMap<>())`: it uses one lock for all calls, and we must lock it ourselves while iterating. The JDK has no concurrent `LinkedHashMap`.

### What do the controller, the service and the repository each do?
The controller speaks HTTP. The service applies the business rules and throws when one is broken. The repository only stores and finds data, and returns an `Optional` when there may be no result. Each layer calls only the one below it.

### What should service methods return?
Create and update return the resulting object. Get returns the object or throws. List returns a `List`, empty if there is nothing. Delete returns `void`. HTTP status codes are the controller's job, not the service's.

### What does each layer take and return for the CRUD operations?
| Operation | Controller (HTTP) | Service | Repository |
|---|---|---|---|
| Create | `POST /products`, 201 + DTO | `Product create(name, price, categoryId)` | `void save(product)` |
| Read one | `GET /products/{id}`, 200 + DTO, or 404 | `Product getById(id)`, or throws | `Optional<Product> findById(id)` |
| Read many | `GET /products`, 200 + list of DTOs | `List<Product> search(keyword)` | `List<Product> findAll()` |
| Update | `PUT` or `PATCH /products/{id}`, 200 + DTO | `Product rename(id, name)`, or throws | `findById`, then `save` |
| Delete | `DELETE /products/{id}`, 204, no body | `void delete(id)`, or throws | `void deleteById(id)` |

### How do you write a service method step by step?
Write the signature first: the parameters are what the caller knows, the return type is what the caller needs. Then fill in the steps that apply: find what is needed (or throw), check the rules that need other data, create or change the object, save it, return it.

### How do you decide where a piece of code belongs?
If it is about HTTP or JSON, it goes to the controller. If one object can check it with its own data, it goes to that object. If it needs other data or other objects, it goes to the service. If it is about how data is stored or found, it goes to the repository.

### Where do we validate data, and why in two places?
The check on the DTO (`@NotBlank` with `@Valid`) gives the API user a clear 400 answer. The check in the constructor of the class, for example `Category`, protects the object whoever creates it. The layers in between do not repeat the check.

### Why is "the name is not blank" checked in `Category`, but "the name is unique" in `CategoryService`?
A `Category` can check its own name with the data it already has. Uniqueness concerns all categories, so the check needs the repository, and the service is the place that has it.

### Should filtering be in the service or in the repository?
Finding data belongs to the repository, so that a database can return only the matching rows. The service decides the rules, for example that a blank keyword gives an empty list.

### How do you read a stack trace?
The first line shows the exception type and message. The `at ...` lines show the calls, with the line that threw it on top. Look for the first line from our own package. If there is a `Caused by`, the last one is usually the real cause.

### What does `String... args` mean?
It is a varargs parameter: the caller can pass any number of values, and inside the method they are an array.

### What is the type of a lambda such as `() -> repository.findById(null)`?
It depends on where it is used: a lambda implements the functional interface that is expected there. In `assertThrows` it is JUnit's `Executable`, which takes nothing and returns nothing. A `Consumer` takes one value, a `Supplier` returns one, a `Function` does both, and a `Predicate` returns a `boolean`.

### How do the common `Map` types differ?
| Type | Order | Thread-safe | `null` key | `null` value | `get` / `put` |
|---|---|---|---|---|---|
| `HashMap` | none | no | yes (one) | yes | O(1) on average |
| `LinkedHashMap` | insertion | no | yes (one) | yes | O(1) on average |
| `TreeMap` | sorted by key | no | no (natural ordering) | yes | O(log n) |
| `ConcurrentHashMap` | none | yes | no | no | O(1) on average |
| `ConcurrentSkipListMap` | sorted by key | yes | no | no | O(log n) on average |
| `Map.of(...)` | none | yes (immutable) | no | no | `get` O(1) on average, `put` throws |

Where a `null` key is not accepted, `get(null)` throws `NullPointerException` too.

### Why does `Product` hold a `categoryId` instead of a `Category` object?
The business rule is that every product must belong to a category, so `categoryId` can't be `null`. That does not require `Product` to know the `Category` class: a `Long` is enough to say which category it is. `Product` stays independent of the `category` package, and renaming a category changes nothing in the products. `Product` can only check that an id was given; `ProductService` checks that the category exists.

### Why does `ProductService` use `CategoryService` and not `CategoryRepository`?
The rules are in the service. `CategoryRepository.findById` only returns an empty `Optional` for a missing category, so `ProductService` would have to repeat the "throw if it does not exist" rule that `CategoryService.getById` already has. When a rule changes, it changes in one place.

### Where does Maven get the libraries from, and what is a transitive dependency?
Maven reads the dependencies in `pom.xml` and looks for each one in the local repository, `~/.m2/repository`. If it is not there, Maven downloads it, by default from Maven Central, and keeps it for the next build and for other projects. Every library has its own `pom.xml` with its own dependencies, and Maven brings those too: they are transitive dependencies. `dependency:tree` shows which library brought which.

## Stage 3: REST and data

### What is an API?
Application Programming Interface: the agreed way one piece of software uses another. It says what can be called, with which input, and what comes back, and hides how the work is done. The public methods of a Java library are an API; a web API is one that is called over HTTP.

### What is REST, and how is a REST API different from other APIs?
REST (Representational State Transfer) is an architectural style for APIs, usually used over HTTP. Every REST API is an API, but not every API is REST. In REST, the address names a resource (`/products/1`), the HTTP method says what to do with it (`GET`, `POST`, `PUT`, `PATCH`, `DELETE`), the status code gives the result, and each request carries everything the server needs (stateless). The data is often JSON, but REST does not require it. Other styles of web API are SOAP, GraphQL and gRPC.

### Are headers and JSON part of REST?
Not by themselves. Headers, methods and status codes belong to HTTP, and JSON is a data format; an API that is not REST can use all of them. REST is about how we use them: addresses for resources, methods with their real meaning, and requests that carry everything the server needs. REST does not require JSON: the client can ask for a format with the `Accept` header, and `Content-Type` says which format the body has.

### What is the difference between Tomcat and Spring MVC?
Tomcat is the web server: it listens on the port, reads the HTTP request, runs it on a thread and sends the response. It knows nothing about our controllers. Spring MVC is the framework on top of it: it decides which controller method handles the request, converts the parameters and turns the result into JSON.

### What happens when a request such as `GET /api/v1/products/1` arrives?
Tomcat accepts it, takes a thread from its pool and passes the request to the `DispatcherServlet` of Spring MVC. The `DispatcherServlet` finds the controller method by the HTTP method and the path, converts `"1"` to a `Long` and calls the method. The controller calls the service, and the service calls the repository. The returned DTO is converted to JSON by Jackson, and Tomcat sends the response.

### What does "embedded Tomcat" mean?
Tomcat is a library inside our jar and starts with our application, in the same JVM process. We don't install a separate server; `java -jar` is enough.

### Should a controller return the DTO directly or a `ResponseEntity`?
Both work. Returning the DTO gives 200 with the DTO as the body, which is enough for a simple `GET`. `ResponseEntity<T>` also lets us set the status code and the headers, for example 201 with a `Location` header after a `POST`. Some projects also wrap every body in their own class, such as `ApiResponse<T>` with `success`, `data` and `message`; HTTP status codes already say most of this.

### Is it wrong to throw an exception when a product is not found?
No. The service cannot return the product it promised, so it throws, and it does not need to know about HTTP. What would be wrong is leaving the exception unhandled, because the client then gets a 500. One central place translates it to the right status code. The alternative is to return an `Optional` and let each controller method build the "not found" response, which repeats the same code.

### Why is a missing product a 404 and not a 500?
4xx means the problem is in the request, 5xx means the server failed. Asking for a product that does not exist is not a server failure. The difference matters to others: a client may retry after a 500 but should not repeat the same request after a 404, and monitoring usually raises an alarm for 5xx.

### How do we turn exceptions into HTTP responses in one place?
With a class marked `@RestControllerAdvice`. Its `@ExceptionHandler` methods run when a controller call throws an exception of the given type or a subclass. We return a `ProblemDetail`, the standard JSON error format (RFC 9457). The service stays free of HTTP, and the controllers need no `try/catch`.

### Why should we not map every `IllegalArgumentException` to 400?
It is a very general exception: the JDK, the libraries and our own code throw it, also for bugs that have nothing to do with the request. Such a bug would look like the client's mistake, and an internal message could reach the client. Map specific exceptions instead, such as `NotFoundException` to 404.

### What do `@RequestBody` and `@Valid` do?
`@RequestBody` tells Spring to convert the JSON body into the parameter's type. `@Valid` makes Spring check the validation annotations on that object, such as `@NotBlank`, before our method runs. If a rule is broken, the method is not called and the client gets a 400. Without `@Valid`, the annotations on the fields of the request are not checked.

### What should a successful `POST` return?
`201 Created`, a `Location` header with the address of the new resource, and usually the created resource in the body. In Spring: `ResponseEntity.created(uri).body(response)`.

### Why are there separate request and response classes?
The client must not send everything we return: the `id` is given by the server. With a separate request class, the client can only set the fields we allow, and the two shapes can change independently.

### The amount passed `@Positive`, but the product was saved with the price 0.00. Why?
Validation runs on the request, before our code. `0.001` is positive, so it passed; then `Money` rounded it to two decimal places. `@Digits(integer = 10, fraction = 2)` on the request rejects an amount with more than two decimal places, so the client gets a 400 instead of a silently changed price.

### How do we tell the client which fields are wrong?
When `@Valid` fails on a request body, Spring throws `MethodArgumentNotValidException`, which holds a list of field errors. Our handler extends `ResponseEntityExceptionHandler`, overrides `handleMethodArgumentNotValid` and adds the field names and messages to the `ProblemDetail` with `setProperty("errors", ...)`. The other Spring MVC errors get the same JSON format from the base class.

### JSON has no `Currency` or `BigDecimal`. How do they get into our request object?
JSON only has strings, numbers, booleans, `null`, objects and arrays. Tomcat passes the body on as bytes; Spring MVC gives it to Jackson, which looks at the type of each record field and converts the value: `"TRY"` with `Currency.getInstance`, `149.90` to a `BigDecimal`. Then it calls the record's constructor.

### What can a controller method receive from a request, and what are the limits?
Path parts (`@PathVariable`), query parameters (`@RequestParam`), headers (`@RequestHeader`), the body (`@RequestBody`) and uploaded files (`MultipartFile`). A body class can hold simple types, enums, dates, lists, maps and other records. Jackson must know how to create the type: an interface without extra information does not work. An unsupported `Content-Type` gives 415, and a value that cannot be converted gives 400 before `@Valid` runs.

### When do we use `@PathVariable`, `@RequestParam` and `@RequestBody`?
`@PathVariable` reads a part of the path and says which resource we mean (`/products/1`). `@RequestParam` reads a query parameter, usually for searching, filtering and paging (`/products?keyword=pen`). `@RequestBody` converts the whole body to an object, usually to create or update something. All three are required by default. `@RequestParam` can also have a `defaultValue`. A method can have only one `@RequestBody`, because the body is read once.

### How many endpoints does a controller usually have?
There is no fixed rule; about 5 to 10 is common. Five of them are the CRUD operations: list, get by id, create, update and delete. The others are actions that belong to the same resource, such as changing the price. When a controller grows well beyond that, it often handles more than one resource and can be split.

### Can a controller call another controller, or use more than one service?
A controller should not call another controller: its job is to translate HTTP, so shared logic belongs in a service that both use. Using more than one service is fine when the endpoint only reads from them and combines the results. When several steps must succeed or fail together (create an order, reduce the stock), they belong in one service method, so that the rule is in one place and can run in one transaction.

### How do we decide which endpoints belong in the same controller?
One controller per resource. Something is a separate resource when it has its own id, its own rules and its own life cycle: a room and its reviews are written by different people and change for different reasons, so they get a `RoomController` and a `ReviewController`. The address can still show the relation (`/rooms/5/reviews`); the path does not decide the class. A part that has no meaning alone, such as the bed type of a room, stays with its owner.

### If a controller combines the results of two services, is that business logic in the controller?
Not if it only reads two results and puts them into one response: that decides how the answer looks, not what is allowed or how something is calculated. It becomes business logic when there is a decision, a calculation or a change of data. Then it moves to a service; if neither service should depend on the other, a third one (for example `RoomDetailService`) uses both. This also helps when several controllers need the same combination.

### Is it a problem if `RoomService` uses `ReviewService`?
Not by itself; services often use other services. The problem is the cycle: `ReviewService` already uses `RoomService` to check that the room exists. With constructor injection neither object can be created first, so Spring Boot stops at startup. Even without Spring, two classes that need each other are hard to change and test separately. Choose one direction: the dependent thing knows the main one (a review cannot exist without a room, a room can exist without reviews).

### A room is deleted and its reviews must go too. How, without a cycle between the services?
First ask if the room should really be deleted: when past orders or reservations point to it, it is usually marked as inactive (soft delete) and the reviews stay. For a real delete, a foreign key with `ON DELETE CASCADE` is the simplest way when the reviews are only rows to remove. When deleting them needs extra work (files, a log), `RoomService` publishes a `RoomDeletedEvent` and the review package listens to it, or a third service calls both in one transaction. In all of these `RoomService` does not know `ReviewService`.

### A page needs a room and its reviews together, but each has its own controller and service. What do we do?
Default: two endpoints, `GET /rooms/5` and `GET /rooms/5/reviews`; the client can call them at the same time, and the reviews keep their own paging. If one answer is needed, add one endpoint that returns the room with a small summary (average, count, the last 3 reviews), built from both services by the controller or by a `RoomDetailService`. For a list of rooms, do not ask for the reviews room by room (1 query for 20 rooms, then 20 more: the N+1 problem); get the averages for all the ids in one query.

### Why does `create` return a `ResponseEntity` and `getById` does not?
It is about the status and the headers, not about an empty result. `create` must answer 201 and add a `Location` header, so it needs a `ResponseEntity`. `getById` always answers 200 when it succeeds, so it returns the DTO. When the product does not exist it returns nothing at all: the service throws, and the exception handler makes the 404.

### In the exception handler class, when do we write `@Override` and when `@ExceptionHandler`?
`@Override` for the exceptions of Spring MVC, such as `MethodArgumentNotValidException`: the base class `ResponseEntityExceptionHandler` already catches them, we only change the answer. `@ExceptionHandler` for our own exceptions, such as `NotFoundException`, which Spring does not know.

### The service already checks that the name is free. Why do we also need a unique index?
"Check, then save" is two steps. Two requests can check at the same moment, both see that the name is free, and both save. The database checks the index during the `INSERT`, so the second one is rejected. The index also covers data that does not come through our service. The service check is still useful, because it can give a clear message.

### Why do we return `ProductResponse` and not `Product`?
The JSON is a contract with the clients; the class is our internal design. With a DTO we can rename or add a field in `Product` without changing the API, and a private field is not published by mistake. The id is not hidden: the client needs it for `/products/1`.

### What would we write without `@PathVariable`, `@RequestParam` and `@RequestBody`?
We would take the raw `HttpServletRequest` and do the work by hand: cut the id out of the path, convert it to a `Long`, read the query parameter, read the body and give it to Jackson, run the validation, and answer 400 for every mistake. The annotations let Spring do this the same way for every endpoint, and the method can be called in a test with normal values.

### What happens if we only forget the annotation?
There is no error at startup. A simple type (`Long`, `String`) is read as an optional query parameter, so the id of `/products/1` is `null`. An object is filled from the query parameters and not from the JSON body, so its fields are `null`.

### We never added Jackson, Tomcat, Hibernate or HikariCP to `pom.xml`. Where do they come from?
From the starters. A starter has almost no code; it is a list of libraries that work together. `spring-boot-starter-webmvc` brings Spring MVC, Tomcat and Jackson; `spring-boot-starter-data-jpa` brings Spring Data JPA, Hibernate and, through the JDBC starter, HikariCP. The parent chooses versions that are tested together. When the libraries are on the classpath, auto-configuration creates their beans.

### Which method names does Spring Data understand, and what happens with the others?
The pattern is `findBy` (also `existsBy`, `countBy`, `deleteBy`) + a field of the entity + a condition: `findByName`, `findByNameContainingIgnoreCase`, `findByCategoryId`. The field must exist in the entity: `findByTitle` on `Category` stops the application at startup with "No property 'title' found". For a query that does not fit a name, we write it ourselves with `@Query`. This is a feature of Spring Data JPA, not of JPA.

### What is the relation between Spring Data JPA, JPA, Hibernate and JDBC?
Each one uses the next: the repository that Spring Data JPA creates calls the interface of JPA (`EntityManager`); Hibernate is the implementation behind it, turns objects into SQL and rows into objects; it sends the SQL through JDBC (Java Database Connectivity), and the PostgreSQL driver talks to the database.

### What does `extends Repository<Category, Long>` mean?
`Repository` is an empty interface of Spring Data. Extending it tells Spring to create the implementation. The two types say which entity it stores (`Category`) and which type its id has (`Long`). We write only the methods we need. `JpaRepository<Category, Long>` is a child of it that already has many methods (`save`, `findAll`, `deleteById`, ...); it is more common, but then a fake for tests has to implement all of them.

### What is the difference between `@Id` and `@GeneratedValue`?
`@Id` says which field is the primary key; every entity needs it. `@GeneratedValue` says that we do not set its value ourselves; with `IDENTITY` the database gives it at the `INSERT`. Without `@GeneratedValue` we must set the id before `save`, otherwise Hibernate throws an exception. That is right only when the id is known beforehand, such as a country code.

### How does Hibernate know that it must write SQL for PostgreSQL?
The URL starts with `jdbc:postgresql:`, so the PostgreSQL driver opens the connection. At startup Hibernate asks this connection for the name and version of the database and chooses the matching dialect. The dialect knows the differences between databases, so we do not have to set it.

### Spring and Hibernate both read annotations and create objects. What is the difference?
They read different annotations and care about different objects. Spring reads `@Service`, `@RestController`, `@Repository` and creates beans: the objects that do the work, one of each, connected to each other. Hibernate reads `@Entity`, `@Id`, `@Embeddable` and handles entities: the objects that hold data, one for each row. An entity is not a bean. Spring Boot starts Hibernate and gives it the `DataSource`; after that Hibernate does its own work. The import shows the owner: `org.springframework...` or `jakarta.persistence...`.
