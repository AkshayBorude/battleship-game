# Battleship Game - Architecture & Design Documentation

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                         Client Layer                         │
│  ┌────────────┐  ┌──────────────────┐  ┌─────────────────┐ │
│  │   Main     │  │ BattleshipGame   │  │ GameTest        │ │
│  │  (Entry)   │  │   Test           │  │                 │ │
│  └────────────┘  └──────────────────┘  └─────────────────┘ │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                      Facade Layer                            │
│                  ┌──────────────────┐                        │
│                  │ BattleshipGame   │                        │
│                  │   (Facade)       │                        │
│                  └──────────────────┘                        │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                     Service Layer                            │
│                  ┌──────────────────┐                        │
│                  │   GameEngine     │                        │
│                  │  (Business Logic)│                        │
│                  └──────────────────┘                        │
│                           │                                  │
│                           │ uses                             │
│                           ▼                                  │
│              ┌────────────────────────┐                      │
│              │    FireStrategy        │ (Strategy Pattern)   │
│              │     (Interface)        │                      │
│              └────────────────────────┘                      │
│                          │                                   │
│                          │ implements                        │
│                          ▼                                   │
│              ┌────────────────────────┐                      │
│              │ RandomFireStrategy     │                      │
│              └────────────────────────┘                      │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                      Model Layer                             │
│  ┌──────────┐  ┌──────────┐  ┌────────────┐  ┌──────────┐ │
│  │  Point   │  │   Ship   │  │   Player   │  │Battlefield│ │
│  └──────────┘  └──────────┘  └────────────┘  └──────────┘ │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                    Utility Layer                             │
│                  ┌──────────────────┐                        │
│                  │  ShipValidator   │                        │
│                  └──────────────────┘                        │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                   Exception Layer                            │
│  ┌─────────────────────────────┐  ┌──────────────────────┐ │
│  │InvalidGameOperationException│  │InvalidShipPlacement  │ │
│  │                             │  │   Exception          │ │
│  └─────────────────────────────┘  └──────────────────────┘ │
└─────────────────────────────────────────────────────────────┘
```

## SOLID Principles Application

### 1. Single Responsibility Principle (SRP)
Each class has one reason to change:

- **Point**: Only changes if coordinate representation changes
- **Ship**: Only changes if ship behavior/properties change
- **Player**: Only changes if player management logic changes
- **Battlefield**: Only changes if grid visualization/state changes
- **GameEngine**: Only changes if game flow logic changes
- **ShipValidator**: Only changes if validation rules change
- **BattleshipGame**: Only changes if API contract changes

### 2. Open/Closed Principle (OCP)
System is open for extension but closed for modification:

- New fire strategies can be added by implementing `FireStrategy` interface
- No need to modify existing `GameEngine` code
- Example: Can add `SmartFireStrategy`, `AdjacentFireStrategy` without touching core logic

```java
public class SmartFireStrategy implements FireStrategy {
    @Override
    public Point generateTarget(Player opponent, Set<Point> firedCoordinates, int battlefieldSize) {
        // Smart targeting logic
    }
}

// Usage - just change the strategy
GameEngine engine = new GameEngine(new SmartFireStrategy());
```

### 3. Liskov Substitution Principle (LSP)
Any `FireStrategy` implementation can substitute another:

- `RandomFireStrategy` can be replaced with any other strategy
- Game behavior remains correct regardless of strategy used
- No behavioral surprises when substituting implementations

### 4. Interface Segregation Principle (ISP)
Interfaces are small and focused:

- `FireStrategy` has single responsibility: generate target
- Clients only depend on methods they use
- No "fat" interfaces forcing implementation of unused methods

### 5. Dependency Inversion Principle (DIP)
High-level modules depend on abstractions:

- `GameEngine` depends on `FireStrategy` interface (abstraction)
- Not dependent on concrete `RandomFireStrategy` implementation
- Easy to swap implementations at runtime or compile time

## Design Patterns Used

### 1. Strategy Pattern
**Where**: `FireStrategy` interface with `RandomFireStrategy` implementation

**Purpose**: Encapsulate firing algorithm and make it interchangeable

**Benefits**:
- Easy to add new firing strategies
- Strategy can be changed at runtime
- Keeps firing logic separate from game engine

### 2. Facade Pattern
**Where**: `BattleshipGame` class

**Purpose**: Provide simplified interface to complex game engine

**Benefits**:
- Hides complexity of game engine
- Provides clean, simple API
- Easier for clients to use

### 3. Value Object Pattern
**Where**: `Point` class

**Purpose**: Immutable object representing coordinates

**Benefits**:
- Thread-safe
- Can be used as map keys
- Prevents accidental modification

## Class Responsibilities

### Model Package (`com.battleship.model`)

#### Point
- Represents immutable (x, y) coordinates
- Provides equality and hashing for use in collections
- Minimal, focused responsibility

#### Ship
- Manages ship state (id, size, center, destroyed status)
- Calculates occupied grid positions
- Detects collisions with other ships
- Checks if hit by missile

#### Player
- Owns a fleet of ships
- Defines territory boundaries
- Checks win/loss conditions
- Retrieves ships at specific coordinates

#### Battlefield
- Manages NxN grid representation
- Tracks fired coordinates (prevents duplicate fires)
- Visualizes battlefield state
- Marks hits and misses

### Service Package (`com.battleship.service`)

#### BattleshipGame (Facade)
- Simple API for clients
- Delegates to GameEngine
- Provides clean interface without exposing complexity

#### GameEngine
- Orchestrates game flow
- Manages turns and player switching
- Validates game state transitions
- Executes game loop until completion
- Uses strategy for firing decisions

### Strategy Package (`com.battleship.strategy`)

#### FireStrategy (Interface)
- Contract for firing algorithms
- Allows multiple implementations
- Decouples algorithm from game engine

#### RandomFireStrategy
- Implements random coordinate targeting
- Avoids already-fired coordinates
- Generates targets within opponent territory

### Util Package (`com.battleship.util`)

#### ShipValidator
- Static utility methods for validation
- Validates ship placement rules
- Checks territory boundaries
- Detects overlapping ships
- Single responsibility: validation only

### Exception Package (`com.battleship.exception`)

#### InvalidGameOperationException
- Thrown for invalid game operations
- Example: Starting game before initialization

#### InvalidShipPlacementException
- Thrown for invalid ship placements
- Example: Overlapping ships, out of bounds

## Data Flow

### Initialization Phase
```
Client → BattleshipGame.initGame()
      → GameEngine.initGame()
      → Creates Battlefield
      → Creates Player A and Player B
      → Defines territories
```

### Ship Addition Phase
```
Client → BattleshipGame.addShip()
      → GameEngine.addShip()
      → ShipValidator.validateShipProperties()
      → Create Ship objects
      → ShipValidator.validateShipPlacement()
      → Add to Player.fleet
```

### Game Execution Phase
```
Client → BattleshipGame.startGame()
      → GameEngine.startGame()
      → GameEngine.playGame() [loop]
          → GameEngine.executeTurn()
              → FireStrategy.generateTarget()
              → Battlefield.recordFire()
              → Player.getShipAt()
              → Ship.destroy() [if hit]
              → Check win condition
              → GameEngine.switchTurns()
          → Repeat until game ends
      → GameEngine.endGame()
```

### Visualization Phase
```
Client → BattleshipGame.viewBattleField()
      → GameEngine.viewBattleField()
      → Creates display Battlefield
      → Places ships from both players
      → Marks hits and misses
      → Battlefield.display()
      → Returns formatted grid
```

## Key Design Decisions

### 1. Square Ship Shape with Center Coordinate
**Decision**: Ships are square-shaped, defined by center point and size

**Rationale**: 
- Simplifies collision detection
- Easy to validate boundaries
- Clear mathematical model
- Size must be even to have integer center

### 2. Territory Division
**Decision**: Battlefield divided vertically (left/right) not horizontally

**Rationale**:
- Natural visualization in grid display
- Clear separation in viewBattleField()
- Easy to validate territory boundaries

### 3. Strategy Pattern for Firing
**Decision**: Encapsulate firing algorithm in strategy interface

**Rationale**:
- Allows future extensions (AI strategies)
- Separates targeting logic from game flow
- Easy to test different strategies
- Follows Open/Closed Principle

### 4. Immutable Point Objects
**Decision**: Point class is immutable

**Rationale**:
- Safe to use as HashMap keys
- Thread-safe
- Prevents accidental coordinate modification
- Value object semantics

### 5. Separate Validation Class
**Decision**: ShipValidator separate from Ship class

**Rationale**:
- Single Responsibility Principle
- Validation rules can change independently
- Static methods for utility functions
- Easy to test validation logic

### 6. Game Loop in Engine
**Decision**: startGame() runs complete game to completion

**Rationale**:
- Matches requirement specification
- Simplifies client code
- Clear game lifecycle
- Automatic turn management

## Extension Points

The design supports easy extension in several areas:

### 1. New Fire Strategies
```java
// Add intelligent targeting
public class IntelligentFireStrategy implements FireStrategy {
    // Track hits and target adjacent cells
}

// Add pattern-based firing
public class PatternFireStrategy implements FireStrategy {
    // Fire in specific patterns (diagonal, spiral, etc.)
}
```

### 2. Different Ship Shapes
```java
// Extend Ship class for different shapes
public class RectangularShip extends Ship {
    // Calculate grids differently
}

public class CircularShip extends Ship {
    // Implement circular collision detection
}
```

### 3. Advanced Battlefield Features
```java
// Add obstacles, fog of war, etc.
public class AdvancedBattlefield extends Battlefield {
    // Additional features
}
```

### 4. Multiplayer Support
```java
// Support more than 2 players
public class MultiplayerGameEngine extends GameEngine {
    // Handle multiple players, round-robin turns
}
```

## Testing Strategy

### Unit Tests
- Test each class independently
- Mock dependencies
- Verify business logic

### Integration Tests
- Test complete game flows
- Verify player interactions
- Test edge cases

### Validation Tests
- Test all error conditions
- Verify exception handling
- Test boundary conditions

## Performance Considerations

### Time Complexity
- **Ship collision detection**: O(n²) worst case where n = ship grids
- **Fire target generation**: O(1) average, O(k) worst case for finding unfired coordinate
- **Game loop**: O(t) where t = number of turns until win

### Space Complexity
- **Battlefield storage**: O(n²) where n = battlefield size
- **Fired coordinates**: O(n²) worst case
- **Ship storage**: O(s × g) where s = ships, g = grids per ship

## Conclusion

This implementation demonstrates:
- Clean architecture with clear separation of concerns
- SOLID principles throughout the codebase
- Extensible design using proven patterns
- Comprehensive validation and error handling
- Production-ready code organization
- Clear documentation and examples

The design allows easy maintenance, testing, and future enhancements while maintaining code quality and readability.
