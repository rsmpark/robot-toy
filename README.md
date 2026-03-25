# Toy Robot Simulator - Test Suite

This project includes a comprehensive set of tests to verify the behavior of the Toy Robot Simulator

## Prerequisites

- **Java 21+**: The project is configured for Java 21
- **Maven**: Ensure Maven is installed to run tests from the command line

## Running Tests (JUnit 5)

The test suite is divided into two levels:
1.  **Unit Tests**: Isolated tests for `Robot`, `Table`, and `CommandProcessor` (using Mockito)
2.  **Integration Tests**: Tests the interaction between core components

### Run all tests via Maven:
```bash
mvn test
```

## Manual Testing (Exercising the App)

You can exercise the application manually using the provided test data files

### Using Maven:
```bash
mvn exec:java -Dexec.mainClass=org.ssnc.interview.ToyRobotApp -Dexec.args=src/test/resources/test-data/inputs/complex.txt
```

Available scenarios:
- `basic`: Basic placement, movement, and reporting
- `rotation`: Tests multiple rotations and placements
- `boundary`: Tests movement at the table edges
- `complex`: A sequence of complex commands
