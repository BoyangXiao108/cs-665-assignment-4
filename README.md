
| CS-665       | Software Design & Patterns |
|--------------|----------------------------|
| Name         | Boyang Xiao                |
| Date         | 11/03/2025                 |
| Course       | Fall                       |
| Assignment # | 4                          |

# Assignment Overview
This assignment focuses on integrating a legacy system with a modern interface.  
The goal is to enable a new customer data access interface (REST API over HTTPS)  
to interact seamlessly with an old legacy system that retrieves data through a USB-connected disk containing binary files.  

The solution demonstrates how to reuse the legacy system’s functionality without modifying its internal implementation,  
by applying a suitable **Software Design Pattern** to bridge the two incompatible interfaces.  
JUnit tests are implemented to verify the system’s behavior and ensure correctness.

# GitHub Repository Link:
https://github.com/BoyangXiao108/cs-665-assignment-4


# Implementation Description 


### Design Pattern Used
This implementation uses the **Adapter Pattern**.  
The legacy system provides a `LegacyCustomerAPI` interface for accessing binary data,  
while the new system requires a `ModernCustomerAPI` interface that returns customer data in JSON format.  
The `LegacyToModernAdapter` class acts as a bridge between these two systems —  
it implements the modern interface and internally uses an instance of the legacy system to fetch data.

### Flexibility
The system is easily extensible.  
- New types of customer APIs (for example, a future GraphQL or gRPC interface) can be added by simply creating a new adapter class that implements the required interface.  
- Since both old and new systems are represented by interfaces, developers can inject different implementations without changing existing code.

### Simplicity and Maintainability
The code is organized into four clear packages:
interfaces/ → defines APIs (LegacyCustomerAPI, ModernCustomerAPI)
legacy/ → contains the old system implementation
adapter/ → implements the Adapter bridging both systems
test/ → contains JUnit tests demonstrating functionality

Each class serves a single, well-defined purpose and follows the Single Responsibility Principle.  
The code is written following the Google Java Style Guide, with clear comments and straightforward logic for maintainability.

### Avoiding Duplicated Code
No duplicated logic exists — all conversions and communication between systems happen through the adapter class.  
This separation ensures that future updates to the legacy or modern APIs only affect their own modules,  
and not the rest of the system.

### Why Adapter Pattern
The Adapter Pattern was chosen because:
- It allows **interface compatibility** between existing code and new systems.
- It supports **code reuse** of the legacy implementation.
- It promotes **loose coupling**, making the system easy to maintain and evolve.
- It avoids rewriting or refactoring the legacy code, which could be risky or expensive.

# Maven Commands

We'll use Apache Maven to compile and run this project. You'll need to install Apache Maven (https://maven.apache.org/) on your system. 

Apache Maven is a build automation tool and a project management tool for Java-based projects. Maven provides a standardized way to build, package, and deploy Java applications.

Maven uses a Project Object Model (POM) file to manage the build process and its dependencies. The POM file contains information about the project, such as its dependencies, the build configuration, and the plugins used for building and packaging the project.

Maven provides a centralized repository for storing and accessing dependencies, which makes it easier to manage the dependencies of a project. It also provides a standardized way to build and deploy projects, which helps to ensure that builds are consistent and repeatable.

Maven also integrates with other development tools, such as IDEs and continuous integration systems, making it easier to use as part of a development workflow.

Maven provides a large number of plugins for various tasks, such as compiling code, running tests, generating reports, and creating JAR files. This makes it a versatile tool that can be used for many different types of Java projects.

## Compile
Type on the command line: 

```bash
mvn clean compile
```



## JUnit Tests
JUnit is a popular testing framework for Java. JUnit tests are automated tests that are written to verify that the behavior of a piece of code is as expected.

In JUnit, tests are written as methods within a test class. Each test method tests a specific aspect of the code and is annotated with the @Test annotation. JUnit provides a range of assertions that can be used to verify the behavior of the code being tested.

JUnit tests are executed automatically and the results of the tests are reported. This allows developers to quickly and easily check if their code is working as expected, and make any necessary changes to fix any issues that are found.

The use of JUnit tests is an important part of Test-Driven Development (TDD), where tests are written before the code they are testing is written. This helps to ensure that the code is written in a way that is easily testable and that all required functionality is covered by tests.

JUnit tests can be run as part of a continuous integration pipeline, where tests are automatically run every time changes are made to the code. This helps to catch any issues as soon as they are introduced, reducing the need for manual testing and making it easier to ensure that the code is always in a releasable state.

To run, use the following command:
```bash
mvn clean test
```


## Spotbugs 

SpotBugs is a static code analysis tool for Java that detects potential bugs in your code. It is an open-source tool that can be used as a standalone application or integrated into development tools such as Eclipse, IntelliJ, and Gradle.

SpotBugs performs an analysis of the bytecode generated from your Java source code and reports on any potential problems or issues that it finds. This includes things like null pointer exceptions, resource leaks, misused collections, and other common bugs.

The tool uses data flow analysis to examine the behavior of the code and detect issues that might not be immediately obvious from just reading the source code. SpotBugs is able to identify a wide range of issues and can be customized to meet the needs of your specific project.

Using SpotBugs can help to improve the quality and reliability of your code by catching potential bugs early in the development process. This can save time and effort in the long run by reducing the need for debugging and fixing issues later in the development cycle. SpotBugs can also help to ensure that your code is secure by identifying potential security vulnerabilities.

Use the following command:

```bash
mvn spotbugs:gui 
```

For more info see 
https://spotbugs.readthedocs.io/en/latest/maven.html

SpotBugs https://spotbugs.github.io/ is the spiritual successor of FindBugs.


## Checkstyle 

Checkstyle is a development tool for checking Java source code against a set of coding standards. It is an open-source tool that can be integrated into various integrated development environments (IDEs), such as Eclipse and IntelliJ, as well as build tools like Maven and Gradle.

Checkstyle performs static code analysis, which means it examines the source code without executing it, and reports on any issues or violations of the coding standards defined in its configuration. This includes issues like code style, code indentation, naming conventions, code structure, and many others.

By using Checkstyle, developers can ensure that their code adheres to a consistent style and follows best practices, making it easier for other developers to read and maintain. It can also help to identify potential issues before the code is actually run, reducing the risk of runtime errors or unexpected behavior.

Checkstyle is highly configurable and can be customized to fit the needs of your team or organization. It supports a wide range of coding standards and can be integrated with other tools, such as code coverage and automated testing tools, to create a comprehensive and automated software development process.

The following command will generate a report in HTML format that you can open in a web browser. 

```bash
mvn checkstyle:checkstyle
```

The HTML page will be found at the following location:
`target/site/checkstyle.html`




