# Contributing to EventBuild

First off, thank you for considering contributing to EventBuild! It's people like you that make open source such a great community to learn, inspire, and create.

## How Can I Contribute?

### Reporting Bugs
If you find a bug, please create a new issue. Include as much detail as possible:
* A clear and descriptive title
* Exact steps to reproduce the issue
* Expected behavior vs. actual behavior
* Your OS, Java version, and any relevant logs

### Suggesting Enhancements
Enhancement suggestions are welcome! When suggesting a feature, please include:
* A clear description of the proposed feature
* Why this feature would be useful
* Possible implementation details or architectural considerations

### Pull Requests
1. Fork the repo and create your branch from `main`.
2. If you've added code that should be tested, add tests!
3. Ensure the test suite passes (`./mvnw clean test`).
4. Make sure your code follows standard Java formatting conventions.
5. Issue that pull request!

## Code Style
* Follow standard Java coding conventions (CamelCase, descriptive variable names).
* Ensure you are using DTOs for all API responses and requests—never expose raw Entities in the Controller layer.
* Use Lombok where appropriate (`@Data`, `@RequiredArgsConstructor`) to reduce boilerplate.
* Keep methods focused and adhere to SOLID principles.

## Setting Up the Development Environment
1. Clone the repository.
2. Ensure you have Java 21 installed.
3. Open the project in IntelliJ IDEA, Eclipse, or VS Code.
4. Run `./mvnw spring-boot:run` to start the embedded server and H2 database.

Thank you for contributing!
