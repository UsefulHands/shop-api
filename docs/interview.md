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
