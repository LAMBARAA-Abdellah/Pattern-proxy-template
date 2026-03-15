# Proxy and Template Method Patterns in Java

This project demonstrates the implementation of two essential design patterns in Java: **Proxy** (Structural) and **Template Method** (Behavioral).

## Patterns Implemented

### 1. Proxy (Virtual Proxy)
The **Proxy Pattern** provides a surrogate or placeholder for another object to control access to it. This implementation uses a **Virtual Proxy** to defer the expensive creation of a `RealImage` until it is actually needed.

- **Objective**: Lazy initialization of resource-intensive objects.
- **Key Components**:
    - `Image`: Common interface.
    - `RealImage`: Resource-intensive object (simulates disk loading).
    - `ProxyImage`: Proxy that manages the lifecycle of `RealImage`.

### 2. Template Method
The **Template Method Pattern** defines the skeleton of an algorithm in a method, deferring some steps to subclasses. It lets subclasses redefine certain steps of an algorithm without changing the algorithm's structure.

- **Objective**: Standardize an algorithm's structure while allowing step-specific implementations.
- **Key Components**:
    - `DataProcessor`: Abstract base class with the `process()` template method.
    - `CSVDataProcessor`: Concrete implementation for CSV files.
    - `JSONDataProcessor`: Concrete implementation for JSON files.

## Getting Started

### Prerequisites
- **Java 21**
- **Maven 3.9+**

### Compilation
```bash
mvn clean compile
```

### Running the Demonstration
```bash
mvn exec:java "-Dexec.mainClass=org.example.patterns.Main"
```

### Running Tests
```bash
mvn test
```

## Project Structure
- `src/main/java/org/example/patterns/proxy`: Proxy pattern implementation.
- `src/main/java/org/example/patterns/template`: Template Method pattern implementation.
- `src/test/java/org/example/patterns`: Unit tests for both patterns.
