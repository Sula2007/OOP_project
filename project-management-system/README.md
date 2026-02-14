# Project Management System

## How to Compile and Run

### Option 1: Compile All at Once (Easiest)

**Windows:**
```bash
cd src
javac app/Main.java
java app.Main
```

**Linux/Mac:**
```bash
cd src
javac app/Main.java
java app.Main
```

### Option 2: Compile with Output Directory

```bash
cd project-management-system
javac -d bin src/domain/*.java src/repository/*.java src/service/*.java src/strategy/*.java src/observer/*.java src/app/*.java
java -cp bin app.Main
```

### Option 3: Compile Each Package Separately

```bash
cd src
javac domain/*.java
javac repository/*.java
javac service/*.java
javac strategy/*.java
javac observer/*.java
javac app/*.java
java app.Main
```

## Project Structure

```
project-management-system/
└── src/
    ├── domain/              # Domain entities
    │   ├── User.java
    │   ├── UserRole.java
    │   ├── Task.java
    │   ├── BugTask.java
    │   ├── FeatureTask.java
    │   ├── TaskStatus.java
    │   ├── TaskPriority.java
    │   ├── Project.java
    │   └── Comment.java
    │
    ├── repository/          # Data access layer
    │   ├── ProjectRepository.java
    │   ├── TaskRepository.java
    │   ├── UserRepository.java
    │   ├── InMemoryProjectRepository.java
    │   ├── InMemoryTaskRepository.java
    │   └── InMemoryUserRepository.java
    │
    ├── service/             # Business logic
    │   ├── ProjectService.java
    │   ├── TaskService.java
    │   └── UserService.java
    │
    ├── strategy/            # Strategy Pattern
    │   ├── TaskSortStrategy.java
    │   ├── PrioritySortStrategy.java
    │   └── DateSortStrategy.java
    │
    ├── observer/            # Observer Pattern
    │   ├── TaskObserver.java
    │   └── NotificationObserver.java
    │
    └── app/                 # Application entry point
        └── Main.java
```

## What the Program Does

1. **CREATE**: Creates users, projects, tasks, subtasks
2. **READ**: Displays all entities
3. **UPDATE**: Updates task statuses, assignments, user roles
4. **DELETE**: Deletes tasks
5. **PATTERNS**: Demonstrates Repository, Strategy, Observer, Composite patterns
6. **SOLID**: Shows all 5 SOLID principles in action

## Requirements

- Java JDK 8 or higher
- No external libraries needed
- No database required (uses in-memory storage)
