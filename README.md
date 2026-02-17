# JavaProject

A basic Java project with Maven build system.

## Project Structure

```
JavaProject/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── example/
│   │               └── project/
│   │                   ├── Main.java
│   │                   └── Calculator.java
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── project/
│                       └── CalculatorTest.java
├── pom.xml
├── .gitignore
└── README.md
```

## Requirements

- Java 11 or higher
- Maven 3.6 or higher

## Building the Project

To compile the project:

```bash
mvn compile
```

## Running the Application

To run the main application:

```bash
mvn exec:java -Dexec.mainClass="com.example.project.Main"
```

Or compile and run:

```bash
mvn package
java -cp target/JavaProject-1.0-SNAPSHOT.jar com.example.project.Main
```

## Running Tests

To run the tests:

```bash
mvn test
```

## Features

- Basic Calculator class with add, subtract, multiply, and divide operations
- JUnit 5 test suite
- Maven build configuration
- Standard Java project structure