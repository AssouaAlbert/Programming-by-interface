# Programming by Interface - Duck Example

This Java program demonstrates the principle of **Programming by Interface** (also known as polymorphism and loose coupling) using a Duck example.

## Key Concepts

### 1. **Interface Segregation**
Rather than creating a monolithic `Duck` interface with all possible behaviors, we create smaller, focused interfaces:
- `Duck`: Basic duck behavior (swimming)
- `Fly`: Flying capability
- `Quack`: Quacking capability

This allows different duck types to implement only the behaviors they support.

### 2. **Polymorphism**
The program treats different duck types uniformly through the `Duck` interface, even though each has different capabilities.

### 3. **Loose Coupling**
Client code depends on interfaces, not concrete implementations, making the code flexible and maintainable.

## Duck Types

### 1. **RealDuck** 🦆
- **Implements**: `Duck`, `Fly`, `Quack`
- **Capabilities**: Can swim, fly, and quack
- **Description**: A natural duck with all typical duck behaviors

### 2. **PlasticDuck** 🏊
- **Implements**: `Duck`, `Quack`
- **Capabilities**: Can swim and quack (squeeze sound)
- **Description**: A bathtub toy duck - can produce sound but cannot fly

### 3. **WoodenDuck** 🪵
- **Implements**: `Duck`
- **Capabilities**: Can swim (float)
- **Limitations**: Cannot fly or quack
- **Description**: A carved wooden duck - static decoration

### 4. **RubberDuck** 🛁
- **Implements**: `Duck`, `Quack`
- **Capabilities**: Can swim and quack (squeak sound)
- **Description**: A bathroom toy duck - makes noise when squeezed but cannot fly

### 5. **StuffedDuck** 🧸
- **Implements**: `Duck`
- **Capabilities**: Can only sit
- **Limitations**: Cannot swim, fly, or quack (on a shelf)
- **Description**: A decorative plush duck

## Project Structure

```
Programming-by-interface/
├── interfaces/
│   ├── Duck.java         # Base interface for all ducks
│   ├── Fly.java          # Interface for flying behavior
│   └── Quack.java        # Interface for quacking behavior
├── ducks/
│   ├── RealDuck.java     # Concrete duck implementation
│   ├── PlasticDuck.java  # Concrete duck implementation
│   ├── WoodenDuck.java   # Concrete duck implementation
│   ├── RubberDuck.java   # Concrete duck implementation
│   └── StuffedDuck.java  # Concrete duck implementation
└── DuckProgram.java      # Main program demonstrating polymorphism
```

## How to Compile and Run

### Compilation
```bash
javac interfaces/*.java ducks/*.java DuckProgram.java
```

### Execution
```bash
java DuckProgram
```

## Output Example

The program demonstrates:
1. **Polymorphic behavior** - All ducks swim (but have different descriptions)
2. **Interface checking** - Using `instanceof` to determine capabilities
3. **Selective method calls** - Only calling `fly()` on flyable ducks, `quack()` on quackable ducks

## Why This Pattern Is Useful

1. **Flexibility**: Adding a new duck type is easy - just create a new class implementing the relevant interfaces
2. **Testability**: You can mock or stub individual interfaces for testing
3. **Maintainability**: Changes to duck behavior don't affect the interface contract
4. **Scalability**: Works well as the number of duck types grows

## Design Principles Applied

- **Open/Closed Principle**: Open for extension (new duck types), closed for modification (existing code)
- **Liskov Substitution Principle**: All duck implementations can be used wherever `Duck` is expected
- **Interface Segregation Principle**: Clients depend only on the methods they use
- **Dependency Inversion**: Main code depends on abstractions (interfaces), not concrete implementations

## Lessons Learned

This example shows that programming against interfaces:
- Makes code more flexible and maintainable
- Allows for easy testing with mock objects
- Enables proper use of polymorphism
- Reduces tight coupling between classes
- Makes adding new types simple without modifying existing code
