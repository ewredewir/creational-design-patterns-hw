# UML Class Diagrams — Design Patterns Homework

Paste each Mermaid block into [mermaid.live](https://mermaid.live) to generate the diagram image.

---

## Project 1: Factory + Prototype Pattern — Document Creation System

```mermaid
classDiagram
    direction TB

    class Document {
        <<abstract>>
        -String title
        -String author
        -String content
        -Date creationDate
        +getType()* String
        +getTitle() String
        +setTitle(String)
        +getAuthor() String
        +getContent() String
        +setContent(String)
        +clone() Document
        +toString() String
    }

    class Report {
        -String reportCategory
        +getType() String
        +getReportCategory() String
        +setReportCategory(String)
        +toString() String
    }

    class Invoice {
        -double amount
        -String recipient
        +getType() String
        +getAmount() double
        +setAmount(double)
        +getRecipient() String
        +setRecipient(String)
        +toString() String
    }

    class Letter {
        -String recipientName
        -String greeting
        +getType() String
        +getRecipientName() String
        +setRecipientName(String)
        +getGreeting() String
        +setGreeting(String)
        +toString() String
    }

    class DocumentFactory {
        +createDocument(String type, String title, String author)$ Document
    }

    class DocumentPrototypeRegistry {
        -Map~String, Document~ prototypes
        +registerPrototype(String name, Document prototype)
        +getClone(String name) Document
        +hasPrototype(String name) boolean
        +listPrototypes()
    }

    class DocumentStore {
        -List~Document~ documents
        +addDocument(Document doc)
        +getAllDocuments() List~Document~
        +findByTitle(String title) Document
        +listDocuments()
        +printDocument(String title)
    }

    Document <|-- Report
    Document <|-- Invoice
    Document <|-- Letter
    Document ..|> Cloneable

    DocumentFactory ..> Document : creates
    DocumentFactory ..> Report : creates
    DocumentFactory ..> Invoice : creates
    DocumentFactory ..> Letter : creates

    DocumentPrototypeRegistry o-- Document : stores prototypes
    DocumentPrototypeRegistry ..> Document : clone()

    DocumentStore o-- Document : manages
```

---

## Project 2: Singleton Pattern — Application Logger

```mermaid
classDiagram
    direction TB

    class Logger {
        -Logger INSTANCE$
        -List~LogEntry~ entries
        -Logger()
        +getInstance()$ Logger
        +log(LogLevel level, String message)
        +info(String message)
        +warning(String message)
        +error(String message)
        +debug(String message)
        +getEntries() List~LogEntry~
        +getEntriesByLevel(LogLevel level) List~LogEntry~
        +clearLogs()
        +getLogCount() int
    }

    class LogEntry {
        -LocalDateTime timestamp
        -LogLevel level
        -String message
        +LogEntry(LogLevel, String)
        +getTimestamp() LocalDateTime
        +getLevel() LogLevel
        +getMessage() String
        +toString() String
    }

    class LogLevel {
        <<enumeration>>
        INFO
        WARNING
        ERROR
        DEBUG
    }

    class UserService {
        -Logger logger
        +createUser(String name)
        +deleteUser(String name)
    }

    class OrderService {
        -Logger logger
        +placeOrder(String item)
        +cancelOrder(String item)
    }

    Logger --> Logger : instance
    Logger o-- LogEntry : stores
    LogEntry --> LogLevel : has

    UserService ..> Logger : getInstance()
    OrderService ..> Logger : getInstance()
```

---

## Project 3: Type Object Pattern — Employee Role System

```mermaid
classDiagram
    direction TB

    class Role {
        -String title
        -double baseSalary
        -String department
        -List~String~ permissions
        +Role(String, double, String)
        +addPermission(String)
        +hasPermission(String) boolean
        +getTitle() String
        +setTitle(String)
        +getBaseSalary() double
        +setBaseSalary(double)
        +getDepartment() String
        +setDepartment(String)
        +getPermissions() List~String~
        +toString() String
    }

    class Employee {
        -String name
        -int id
        -double performanceRating
        -Role role
        +Employee(String, int, Role)
        +getBaseSalary() double
        +getDepartment() String
        +getRoleTitle() String
        +hasPermission(String) boolean
        +getName() String
        +getId() int
        +getPerformanceRating() double
        +setPerformanceRating(double)
        +getRole() Role
        +setRole(Role)
        +getCalculatedSalary() double
        +toString() String
    }

    class RoleRegistry {
        -Map~String, Role~ roles
        +registerRole(Role)
        +getRole(String) Role
        +hasRole(String) boolean
        +listRoles()
    }

    Employee --> Role : delegates to (type object)
    RoleRegistry o-- Role : manages

    note for Role "TYPE OBJECT:\nShared properties for all\nEmployees with this role.\nChanging Role affects all\nits Employees instantly."
```

---

## Large Class Refactoring (Project 1 — Before vs After)

```mermaid
classDiagram
    direction LR

    class DocumentManagerBefore {
        <<BEFORE - Large Class>>
        -List documents
        -Map templates
        +createDocument(String, String, String) Map
        +registerTemplate(String, Map)
        +cloneTemplate(String) Map
        +listDocuments()
        +findByTitle(String) Map
        +printDocument(String)
    }

    class DocumentFactory {
        <<AFTER - Factory>>
        +createDocument(String, String, String)$ Document
    }

    class DocumentPrototypeRegistry {
        <<AFTER - Prototype>>
        -Map prototypes
        +registerPrototype(String, Document)
        +getClone(String) Document
        +listPrototypes()
    }

    class DocumentStore {
        <<AFTER - Store>>
        -List documents
        +addDocument(Document)
        +findByTitle(String) Document
        +listDocuments()
        +printDocument(String)
    }

    DocumentManagerBefore ..> DocumentFactory : refactored into
    DocumentManagerBefore ..> DocumentPrototypeRegistry : refactored into
    DocumentManagerBefore ..> DocumentStore : refactored into
```
