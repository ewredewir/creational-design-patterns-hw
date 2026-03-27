# Design Patterns Homework

Four design patterns implemented in Java across three independent projects, plus a large class refactoring exercise.

| Project | Patterns | Domain |
|---------|----------|--------|
| Project 1 | Factory + Prototype | Document Creation System |
| Project 2 | Singleton | Application Logger |
| Project 3 | Type Object | Employee Role System |

---

## Prerequisites

- **Docker** (no local Java installation needed)

---

## Running with Docker Compose

The easiest way to build and run all projects (container name: `design-patterns-demo`):

```bash
docker compose up --build
```

This triggers `MainDriver`, which runs all three project demos sequentially.

---

## Running with Docker (Manual)

Build the Docker image once:

```bash
docker build -t design-patterns-demo .
```

### Running All Projects

```bash
docker run --rm design-patterns-demo
```

### Running Each Project Independently

```bash
# Project 1 — Before refactoring (large class)
docker compose run --rm homework1 java -cp /app/project1_factory_prototype DocumentManagerBefore

# Project 1 — After refactoring (Factory + Prototype + Store)
docker compose run --rm homework1 java -cp /app/project1_factory_prototype DocumentManagerDriver

# Project 2 — Singleton Logger
docker compose run --rm homework1 java -cp /app/project2_singleton LoggerDemo

# Project 3 — Type Object Employee Roles
docker compose run --rm homework1 java -cp /app/project3_type_object EmployeeDemo
```

---

## Project 1: Factory + Prototype + Large Class Refactoring

**Domain**: Document Creation System (Reports, Invoices, Letters)

### Factory Pattern

`DocumentFactory.createDocument(type, title, author)` returns the correct `Document` subclass based on a type string (`"report"`, `"invoice"`, `"letter"`). The client doesn't need to know which concrete class is instantiated.

**Classes**: `DocumentFactory`, `Document` (abstract), `Report`, `Invoice`, `Letter`

### Prototype Pattern

`DocumentPrototypeRegistry` stores named document templates. Calling `getClone(name)` returns a clone of the stored prototype via `Document.clone()`. This avoids running the expensive constructor again — the already-initialized object is copied in memory.

**Classes**: `DocumentPrototypeRegistry`, `Document` (implements `Cloneable`), `Report`, `Invoice`, `Letter`

**100,000 Document Benchmark**: The driver creates 100,000 invoices using both Factory (new constructor each time) and Prototype (clone from template). Each `Document` constructor runs a simulated expensive initialization (500-iteration hash computation). Results:

- Factory: ~900 ms (runs expensive init 100,000 times)
- Prototype: ~20 ms (clones already-initialized object)
- **Prototype is ~40-60x faster**

Real-world expensive operations that Prototype skips: database lookups, XML/JSON parsing, network calls, complex computations.

### Large Class Refactoring

`DocumentManagerBefore.java` is a single class with 6 methods handling document creation, template cloning, storage, listing, finding, and printing. It is refactored into three focused classes:

| Before (1 class) | After (3 classes) |
|---|---|
| `createDocument()` | `DocumentFactory` |
| `registerTemplate()`, `cloneTemplate()` | `DocumentPrototypeRegistry` |
| `listDocuments()`, `findByTitle()`, `printDocument()` | `DocumentStore` |

**Files**:
- `DocumentManagerBefore.java` — the large class (before refactoring, shown for comparison)
- `Document.java` — abstract base class implementing `Cloneable`
- `Report.java`, `Invoice.java`, `Letter.java` — concrete document types
- `DocumentFactory.java` — Factory pattern
- `DocumentPrototypeRegistry.java` — Prototype pattern
- `DocumentStore.java` — document storage and retrieval
- `DocumentManagerDriver.java` — main driver

---

## Project 2: Singleton Pattern

**Domain**: Application-wide Logger

`Logger` uses eager static initialization with a private constructor. `Logger.getInstance()` is the single global access point. Two independent services (`UserService`, `OrderService`) both obtain the logger and write to it — all log entries end up in the same shared instance.

**What the demo shows**:
- `logger1 == logger2` is `true` (same object reference)
- Both hashCodes are identical
- UserService and OrderService log independently, but all 9 entries are collected in one Logger
- Logs can be filtered by level (INFO, WARNING, ERROR, DEBUG)

**Files**:
- `LogLevel.java` — enum with four severity levels
- `LogEntry.java` — data class with timestamp, level, and message
- `Logger.java` — Singleton with private constructor and `static getInstance()`
- `LoggerDemo.java` — main driver with two simulated services

---

## Project 3: Type Object Pattern

**Domain**: Employee Role System

Instead of subclassing `Employee` for each job type (Manager, Developer, Designer), a `Role` object acts as the **type object** that holds shared properties: title, base salary, department, and permissions. Each `Employee` references a `Role` and delegates shared queries to it.

**What the demo shows**:
- Employees are created referencing a Role (no subclassing)
- Permission checks are delegated: `employee.hasPermission("WRITE_CODE")` → `role.hasPermission("WRITE_CODE")`
- **Changing the Developer role's salary from $75,000 to $82,000 instantly updates all developer employees** (Bob, Carol, Eve) — because they share the same Role object
- Adding a permission to the Developer role is immediately reflected in all developers
- Each employee also has own properties (name, id, performance rating) and a calculated effective salary

**Files**:
- `Role.java` — the type object: title, baseSalary, department, permissions
- `Employee.java` — references a Role, delegates shared properties, owns individual state
- `RoleRegistry.java` — stores and retrieves available roles
- `EmployeeDemo.java` — main driver

---

## UML Class Diagrams

Mermaid code for all UML class diagrams is in `uml_diagrams.md`. To render:

1. Open [mermaid.live](https://mermaid.live)
2. Paste each code block
3. Export as PNG/SVG

Four diagrams are provided:
- Project 1: Factory + Prototype class hierarchy
- Project 2: Singleton Logger
- Project 3: Type Object Employee Roles
- Refactoring: Before vs After comparison

---

## File Structure

```
homework1/
├── Dockerfile
├── README.md
├── uml_diagrams.md
├── driver/
│   └── MainDriver.java
├── project1_factory_prototype/
│   ├── DocumentManagerBefore.java
│   ├── Document.java
│   ├── Report.java
│   ├── Invoice.java
│   ├── Letter.java
│   ├── DocumentFactory.java
│   ├── DocumentPrototypeRegistry.java
│   ├── DocumentStore.java
│   └── DocumentManagerDriver.java
├── project2_singleton/
│   ├── LogLevel.java
│   ├── LogEntry.java
│   ├── Logger.java
│   └── LoggerDemo.java
└── project3_type_object/
    ├── Role.java
    ├── Employee.java
    ├── RoleRegistry.java
    └── EmployeeDemo.java
```
