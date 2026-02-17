# JavaProject

A Java application built with Maven.

## Description

This is a starter Java project with Maven build system, complete with all the essential files and structure needed for Java development.

## Prerequisites

- Java JDK 11 or higher
- Maven 3.6 or higher

## Project Structure

```
JavaProject/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/irivalether/javaproject/
│   │   │       └── App.java
│   │   └── resources/
│   └── test/
│       ├── java/
│       │   └── com/irivalether/javaproject/
│       │       └── AppTest.java
│       └── resources/
├── pom.xml
├── .gitignore
├── LICENSE
├── CONTRIBUTING.md
└── README.md
```

## Getting Started

### Clone the repository

```bash
git clone https://github.com/iRivalAether/JavaProject.git
cd JavaProject
```

### Build the project

```bash
mvn clean install
```

### Run the application

```bash
mvn exec:java -Dexec.mainClass="com.irivalether.javaproject.App"
```

Or run the JAR file:

```bash
java -jar target/javaproject-1.0.0-SNAPSHOT.jar
```

### Run tests

```bash
mvn test
```

### Clean build artifacts

```bash
mvn clean
```

## Development

### Running in your IDE

Import the project as a Maven project in your favorite IDE (IntelliJ IDEA, Eclipse, VS Code, etc.).

### Adding dependencies

Add dependencies to the `pom.xml` file in the `<dependencies>` section.

### Creating new classes

Add new Java classes in `src/main/java/com/irivalether/javaproject/` directory.

### Writing tests

Add test classes in `src/test/java/com/irivalether/javaproject/` directory using JUnit 5.

## Contributing

Please read [CONTRIBUTING.md](CONTRIBUTING.md) for details on our code of conduct and the process for submitting pull requests.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Authors

- **iRivalAether** - *Initial work*

## Acknowledgments

- Built with Maven
- Uses JUnit 5 for testing