# Battleship Game - Quick Reference Guide

## Quick Start

```java
import com.battleship.service.BattleshipGame;

// Create game
BattleshipGame game = new BattleshipGame();

// Initialize 10x10 battlefield
game.initGame(10);

// Add ships (id, size, xA, yA, xB, yB)
game.addShip("SH1", 2, 2, 2, 6, 2);
game.addShip("SH2", 2, 2, 6, 7, 7);

// View setup (optional)
game.viewBattleField();

// Play game
game.startGame();
```

## API Reference

### initGame(int n)
```java
game.initGame(10);  // Creates 10x10 battlefield
```
- **n**: Battlefield size (must be even, positive)
- **Effect**: PlayerA gets X[0, n/2-1], PlayerB gets X[n/2, n-1]

### addShip(String id, int size, int xPosPlayerA, int yPosPlayerA, int xPosPlayerB, int yPosPlayerB)
```java
game.addShip("SH1", 4, 2, 2, 7, 2);
```
- **id**: Unique ship identifier (e.g., "SH1")
- **size**: Ship size - must be even (e.g., 2, 4, 6)
- **xPosPlayerA, yPosPlayerA**: PlayerA ship center
- **xPosPlayerB, yPosPlayerB**: PlayerB ship center
- **Effect**: Adds ship to both players

### startGame()
```java
game.startGame();  // Plays until one player wins
```
- **Effect**: 
  - PlayerA always goes first
  - Alternates turns automatically
  - Displays results of each turn
  - Announces winner

### viewBattleField()
```java
game.viewBattleField();  // Shows current state
```
- **Display**:
  - `A-SH1`, `A-SH2`: PlayerA ships
  - `B-SH1`, `B-SH2`: PlayerB ships
  - `X`: Hit/destroyed
  - `O`: Miss
  - `~`: Water

## Ship Placement Rules

### Size Calculation
For a ship with **center (X, Y)** and **size S**:
- Occupies all grids from **(X-S/2, Y-S/2)** to **(X+S/2, Y+S/2)**

### Example
```
Ship: center=(2, 2), size=4
Corners: (0,0), (4,0), (0,4), (4,4)
Occupies: All grids in 5×5 area
```

```
Grid visualization:
  0  1  2  3  4
0 S  S  S  S  S
1 S  S  S  S  S
2 S  S  C  S  S  (C = center)
3 S  S  S  S  S
4 S  S  S  S  S
```

## Territory Boundaries

### For 10x10 battlefield:
```
PlayerA: X[0-4], Y[0-9]  (Left half)
PlayerB: X[5-9], Y[0-9]  (Right half)
```

### Validation:
- Ship must fit entirely within territory
- Ships cannot overlap
- Ships can touch boundaries

## Common Patterns

### Small Game (8x8, 3 ships)
```java
game.initGame(8);
game.addShip("SH1", 2, 1, 2, 5, 2);
game.addShip("SH2", 2, 2, 5, 6, 5);
game.addShip("SH3", 2, 1, 6, 5, 6);
game.startGame();
```

### Medium Game (12x12, 4 ships)
```java
game.initGame(12);
game.addShip("SH1", 2, 1, 1, 7, 1);
game.addShip("SH2", 2, 3, 3, 9, 3);
game.addShip("SH3", 4, 2, 7, 8, 7);
game.addShip("SH4", 2, 4, 9, 10, 9);
game.startGame();
```

### Large Game (16x16, 5 ships)
```java
game.initGame(16);
game.addShip("SH1", 2, 2, 2, 10, 2);
game.addShip("SH2", 2, 2, 6, 10, 6);
game.addShip("SH3", 4, 3, 10, 11, 10);
game.addShip("SH4", 2, 5, 5, 13, 5);
game.addShip("SH5", 2, 5, 13, 13, 13);
game.startGame();
```

## Error Handling

### Common Errors

#### Odd Battlefield Size
```java
game.initGame(9);  // ✗ Error: must be even
```

#### Odd Ship Size
```java
game.addShip("SH1", 3, 2, 2, 7, 7);  // ✗ Error: must be even
```

#### Ship Outside Territory
```java
game.initGame(10);
game.addShip("SH1", 4, 8, 5, 6, 5);  // ✗ Error: PlayerA ship at x=8
```

#### Overlapping Ships
```java
game.addShip("SH1", 4, 2, 2, 6, 6);
game.addShip("SH2", 4, 2, 2, 7, 7);  // ✗ Error: overlaps SH1
```

## Sample Output

```
Game initialized with battlefield size: 10x10
PlayerA territory: X[0-4], Y[0-9]
PlayerB territory: X[5-9], Y[0-9]

Ship 'SH1' added successfully:
  PlayerA: Center=(2, 2), Size=2
  PlayerB: Center=(6, 2), Size=2

=== BATTLEFIELD VIEW ===

     0  1  2  3  4  5  6  7  8  9
   ------------------------------
 0|  ~  ~  ~  ~  ~  ~  ~  ~  ~  ~
 1|  ~ A- A- A-  ~  ~ B- B- B-  ~
 2|  ~ A- A- A-  ~  ~ B- B- B-  ~
 3|  ~ A- A- A-  ~  ~ B- B- B-  ~
 4|  ~  ~  ~  ~  ~  ~  ~  ~  ~  ~

============================================================
GAME STARTED!
PlayerA has 3 ships
PlayerB has 3 ships
============================================================

--- Turn 1 ---
PlayerA's turn: Missile fired at (7, 2). "Hit".
PlayerB's ship with id "SH1" destroyed.

--- Turn 2 ---
PlayerB's turn: Missile fired at (2, 1). "Miss".

--- Turn 3 ---
PlayerA's turn: Missile fired at (6, 6). "Hit".
PlayerB's ship with id "SH2" destroyed.

============================================================
GAME OVER!
PlayerA wins! All of PlayerB's ships have been destroyed.
============================================================
```

## Tips & Best Practices

### 1. Ship Placement
- Start with smaller ships (size=2)
- Spread ships across territory
- Leave space between ships for easier debugging

### 2. Battlefield Size
- Use even numbers: 8, 10, 12, 14, 16
- Larger = longer games
- Match size to number of ships

### 3. Testing
- Use viewBattleField() before starting
- Verify ship positions
- Check for overlaps visually

### 4. Multiple Games
- Create new BattleshipGame() instance for each game
- Don't reuse the same instance

## Compilation & Execution

### Compile
```bash
cd battleship/src
javac com/battleship/*.java com/battleship/*/*.java
```

### Run
```bash
# Main demo
java com.battleship.Main

# Tests
java com.battleship.BattleshipGameTest
```

### Using Build Script
```bash
cd battleship
./build.sh
```

## Package Structure

```
com.battleship
├── Main.java                    # Main demo
├── BattleshipGameTest.java      # Tests
├── model/                       # Domain models
│   ├── Battlefield.java
│   ├── Player.java
│   ├── Point.java
│   └── Ship.java
├── service/                     # Business logic
│   ├── BattleshipGame.java     # API facade
│   └── GameEngine.java         # Game logic
├── strategy/                    # Strategy pattern
│   ├── FireStrategy.java
│   └── RandomFireStrategy.java
├── exception/                   # Exceptions
│   ├── InvalidGameOperationException.java
│   └── InvalidShipPlacementException.java
└── util/                        # Utilities
    └── ShipValidator.java
```

## Advanced Usage

### Custom Game Loop
```java
// Access game engine for advanced control
BattleshipGame game = new BattleshipGame();
game.initGame(10);
// ... add ships ...

GameEngine engine = game.getGameEngine();
// Access internal state if needed
```

### Extending Fire Strategy
```java
import com.battleship.strategy.FireStrategy;

public class CustomStrategy implements FireStrategy {
    @Override
    public Point generateTarget(Player opponent, 
                               Set<Point> firedCoordinates, 
                               int battlefieldSize) {
        // Your custom logic
    }
}
```

## Troubleshooting

### Issue: "Cannot add ships after game has started"
**Solution**: Call addShip() before startGame()

### Issue: "Ship overlaps with existing ship"
**Solution**: Check ship coordinates and sizes, ensure no overlap

### Issue: "Battlefield size must be even"
**Solution**: Use even numbers (8, 10, 12, etc.)

### Issue: "Ship is outside territory"
**Solution**: 
- Check PlayerA ships: X must be in [0, n/2-1]
- Check PlayerB ships: X must be in [n/2, n-1]
- Y must be in [0, n-1] for both

## Support

For issues or questions:
1. Check this quick reference
2. Review README.md for detailed documentation
3. See ARCHITECTURE.md for design details
4. Run BattleshipGameTest.java for examples
