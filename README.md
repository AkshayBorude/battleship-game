# Battleship Game

A complete implementation of the classic Battleship game in Java, following SOLID principles and best practices.

## Features

- **Square Battlefield**: Configurable NxN grid divided equally between two players
- **Ship Management**: Add ships with custom sizes and positions
- **Random Fire Strategy**: Missiles fired at random coordinates in opponent's territory
- **Collision Detection**: Prevents ship overlap and validates placement
- **Visual Battlefield**: Optional battlefield visualization showing all ships and hits/misses
- **Complete Game Loop**: Automated gameplay until one player wins

## Architecture & Design Patterns

This implementation follows **SOLID principles** and uses several design patterns:

### 1. Single Responsibility Principle (SRP)
- **Point**: Represents coordinates
- **Ship**: Manages ship state and collision detection
- **Player**: Manages player's fleet and territory
- **Battlefield**: Manages grid state and visualization
- **ShipValidator**: Validates ship placements (separated from business logic)
- **GameEngine**: Manages game flow and turn execution

### 2. Open/Closed Principle (OCP)
- **FireStrategy Interface**: Allows extension with new firing strategies without modifying existing code
- **RandomFireStrategy**: Implements the random fire strategy

### 3. Liskov Substitution Principle (LSP)
- Any implementation of `FireStrategy` can be used interchangeably
- Strategy pattern ensures proper substitutability

### 4. Interface Segregation Principle (ISP)
- Small, focused interfaces (`FireStrategy`)
- No client forced to depend on unused methods

### 5. Dependency Inversion Principle (DIP)
- `GameEngine` depends on `FireStrategy` interface, not concrete implementation
- `BattleshipGame` provides a facade over `GameEngine`

### Design Patterns Used
- **Strategy Pattern**: `FireStrategy` for different firing mechanisms
- **Facade Pattern**: `BattleshipGame` provides simplified API
- **Builder Pattern**: Ship construction with validation

## Project Structure

```
battleship/
└── src/
    └── com/
        └── battleship/
            ├── Main.java                          # Main entry point
            ├── BattleshipGameTest.java            # Comprehensive tests
            ├── model/                             # Domain models
            │   ├── Point.java                     # Coordinate representation
            │   ├── Ship.java                      # Ship entity
            │   ├── Player.java                    # Player entity
            │   └── Battlefield.java               # Battlefield grid
            ├── service/                           # Business logic
            │   ├── BattleshipGame.java           # API Facade
            │   └── GameEngine.java               # Game logic
            ├── strategy/                          # Strategy pattern
            │   ├── FireStrategy.java             # Strategy interface
            │   └── RandomFireStrategy.java       # Random fire implementation
            ├── exception/                         # Custom exceptions
            │   ├── InvalidGameOperationException.java
            │   └── InvalidShipPlacementException.java
            └── util/                              # Utilities
                └── ShipValidator.java             # Ship validation logic
```

## API Documentation

### Mandatory APIs

#### 1. `initGame(int n)`
Initializes the game with an NxN battlefield.
- **Parameters**: `n` - Size of battlefield (must be even and positive)
- **Behavior**: 
  - Left half (X: 0 to N/2-1) assigned to PlayerA
  - Right half (X: N/2 to N-1) assigned to PlayerB
  - Both players span full Y-axis (0 to N-1)

```java
game.initGame(10); // Creates 10x10 battlefield
```

#### 2. `addShip(String id, int size, int xPosPlayerA, int yPosPlayerA, int xPosPlayerB, int yPosPlayerB)`
Adds a ship to both players' fleets.
- **Parameters**:
  - `id` - Unique ship identifier
  - `size` - Ship size (must be even for square placement)
  - `xPosPlayerA, yPosPlayerA` - Center coordinates for PlayerA's ship
  - `xPosPlayerB, yPosPlayerB` - Center coordinates for PlayerB's ship
- **Ship Placement**: Square-shaped ship with size S and center at (X, Y) occupies all grids from (X-S/2, Y-S/2) to (X+S/2, Y+S/2)
- **Validation**: 
  - Ships must be within respective territories
  - No overlapping ships
  - Ships can touch boundaries

```java
game.addShip("SH1", 4, 2, 2, 7, 2); // Size 4 ship centered at (2,2) for A, (7,2) for B
```

#### 3. `startGame()`
Begins the game with PlayerA taking the first turn.
- **Behavior**:
  - Validates equal fleet sizes
  - Executes turns alternately
  - Displays results after each missile
  - Continues until one player's fleet is destroyed

```java
game.startGame();
```

### Optional APIs

#### 4. `viewBattleField()`
Displays the current battlefield state.
- **Display Format**:
  - `A-SHX` - PlayerA's ship with id SHX
  - `B-SHX` - PlayerB's ship with id SHX
  - `X` - Destroyed ship/hit
  - `O` - Miss
  - `~` - Water

```java
game.viewBattleField();
```

## Game Rules

1. **Battlefield Division**: NxN grid split vertically into two equal halves
2. **Ship Properties**:
   - Square-shaped
   - Stationary
   - Size must be even
   - Positioned by center coordinate
3. **Ship Placement**:
   - Must be within player's territory
   - Cannot overlap other ships
   - Can touch boundaries with other ships
4. **Gameplay**:
   - PlayerA always starts first
   - Random coordinate fire strategy
   - One missile per turn
   - No duplicate firing coordinates throughout the game
5. **Win Condition**: All opponent ships destroyed

## Example Usage

### Basic Example
```java
BattleshipGame game = new BattleshipGame();

// Initialize 8x8 battlefield
game.initGame(8);

// Add ships (both players get equal fleet)
game.addShip("SH1", 2, 1, 2, 5, 2);
game.addShip("SH2", 2, 2, 5, 6, 5);
game.addShip("SH3", 2, 1, 6, 5, 6);

// View initial setup
game.viewBattleField();

// Start and play game
game.startGame();
```

### Sample Output
```
Game initialized with battlefield size: 8x8
PlayerA territory: X[0-3], Y[0-7]
PlayerB territory: X[4-7], Y[0-7]

Ship 'SH1' added successfully:
  PlayerA: Center=(1, 2), Size=2
  PlayerB: Center=(5, 2), Size=2

=== BATTLEFIELD VIEW ===

     0  1  2  3  4  5  6  7
   ------------------------
 0|  ~  ~  ~  ~  ~  ~  ~  ~
 1|  ~ A- A- A-  ~ B- B- B-
 2|  ~ A- A- A-  ~ B- B- B-
 3|  ~ A- A- A-  ~ B- B- B-
 4|  ~  ~  ~  ~  ~  ~  ~  ~
 5|  ~ A- A- A-  ~ B- B- B-
 6|  ~ A- A- A-  ~ B- B- B-
 7|  ~ A- A- A-  ~ B- B- B-

============================================================
GAME STARTED!
PlayerA has 3 ships
PlayerB has 3 ships
============================================================

--- Turn 1 ---
PlayerA's turn: Missile fired at (6, 5). "Hit".
PlayerB's ship with id "SH2" destroyed.

--- Turn 2 ---
PlayerB's turn: Missile fired at (1, 6). "Hit".
PlayerA's ship with id "SH3" destroyed.

...

============================================================
GAME OVER!
PlayerA wins! All of PlayerB's ships have been destroyed.
============================================================
```

## Compilation and Execution

### Compile
```bash
cd battleship/src
javac com/battleship/*.java com/battleship/*/*.java
```

### Run Main Demo
```bash
java com.battleship.Main
```

### Run Comprehensive Tests
```bash
java com.battleship.BattleshipGameTest
```

## Validation & Error Handling

The game includes comprehensive validation:

1. **Battlefield Validation**:
   - Size must be positive and even
   
2. **Ship Validation**:
   - ID cannot be null or empty
   - Size must be positive and even
   - Center coordinates must be within battlefield
   - Ships must be within player's territory
   - Ships cannot overlap

3. **Game Flow Validation**:
   - Cannot add ships after game starts
   - Both players must have equal fleets
   - Cannot fire at same coordinates twice

## Extensibility

The architecture allows easy extension:

1. **New Fire Strategies**: Implement `FireStrategy` interface
   ```java
   public class SmartFireStrategy implements FireStrategy {
       @Override
       public Point generateTarget(Player opponent, Set<Point> firedCoordinates, int battlefieldSize) {
           // Implement smart targeting logic
       }
   }
   ```

2. **Custom Validators**: Extend `ShipValidator` for additional rules

3. **Different Ship Shapes**: Modify `Ship` class calculation logic

4. **AI Players**: Create player implementations with different strategies

## Testing

The `BattleshipGameTest` class includes:
- Basic gameplay scenarios
- Invalid input handling
- Edge cases (overlapping ships, boundary conditions)
- Large battlefield scenarios

## License

This is a demonstration project for educational purposes.

## Author

Battleship Game Implementation following SOLID principles
