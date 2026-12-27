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

### What is the difference between `Optional.of` and `Optional.ofNullable`?
`Optional.of(null)` throws a `NullPointerException`. `Optional.ofNullable(null)` returns an empty `Optional`. We use `ofNullable` in `findById` because `map.get(id)` can return `null`.

### Why does `findAll` return `List.copyOf(...)`? Does it protect the products too?
The caller gets an unmodifiable copy, so adding to or removing from it is not possible and the repository's map is safe. The copy is shallow: the list holds the same `Product` objects, so calling `rename` on one of them also changes the product in the repository.

### When are two `List` objects equal?
When they have the same size and the elements at each position are equal. The order matters, so `List.of("b", "a")` is not equal to `List.of("a", "b")`. The implementation does not matter: an `ArrayList` can be equal to a list made with `List.of`.

## Stage 2: Spring basics

### What is a bean, and how does Spring find our classes?
A bean is an object that the Spring container creates and manages. At startup, component scan looks in the package of the `@SpringBootApplication` class and below it for classes marked with `@Component` or an annotation based on it, such as `@Service` and `@Repository`. Being in the project is not enough: a class without such an annotation does not become a bean this way.

### Why is `@Repository` on `InMemoryProductRepository` and not on the `ProductRepository` interface?
To create a bean, Spring has to create an object, and an interface cannot be instantiated. So we mark the concrete class. `ProductService` still asks for the interface, and Spring passes the bean that implements it.

### What does "required a bean of type ... that could not be found" mean?
A class needs a dependency, but the container has no bean of that type. Common reasons are a missing annotation or a class outside the scanned packages. The application fails at startup, so we notice the problem early.
