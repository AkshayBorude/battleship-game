# Ship Placement Guide

## Understanding Ship Placement

### How Ships Occupy Space

Ships are **square-shaped** and occupy multiple grids based on their center coordinate and size.

For a ship with:
- **Center at (X, Y)**
- **Size S** (must be even)

The ship occupies all grids from:
- **(X - S/2, Y - S/2)** to **(X + S/2, Y + S/2)**

### Examples

#### Size 2 Ship at Center (1, 1)
```
Occupies: (0,0) to (2,2) - a 3×3 area

Grid:
  0  1  2
0 S  S  S
1 S  C  S  (C = center at 1,1)
2 S  S  S
```

#### Size 2 Ship at Center (2, 2)
```
Occupies: (1,1) to (3,3) - a 3×3 area

Grid:
  0  1  2  3
0 ~  ~  ~  ~
1 ~  S  S  S
2 ~  S  C  S  (C = center at 2,2)
3 ~  S  S  S
```

#### Size 4 Ship at Center (2, 2)
```
Occupies: (0,0) to (4,4) - a 5×5 area

Grid:
  0  1  2  3  4
0 S  S  S  S  S
1 S  S  S  S  S
2 S  S  C  S  S  (C = center at 2,2)
3 S  S  S  S  S
4 S  S  S  S  S
```

## Territory Boundaries

For an **NxN battlefield**:

### PlayerA Territory
- **X-range**: [0, N/2 - 1]
- **Y-range**: [0, N - 1]

### PlayerB Territory
- **X-range**: [N/2, N - 1]
- **Y-range**: [0, N - 1]

### Example: 10×10 Battlefield
- **PlayerA**: X[0-4], Y[0-9]
- **PlayerB**: X[5-9], Y[0-9]

### Example: 12×12 Battlefield
- **PlayerA**: X[0-5], Y[0-11]
- **PlayerB**: X[6-11], Y[0-11]

## Valid Ship Placements

### For 10×10 Battlefield

#### PlayerA Territory (X[0-4], Y[0-9])

**Size 2 Ships** (occupy 3×3 area, center ±1):
```
Valid centers: X[1-3], Y[1-8]

✓ VALID:   (1, 1) - occupies (0,0) to (2,2)
✓ VALID:   (2, 5) - occupies (1,4) to (3,6)
✓ VALID:   (3, 8) - occupies (2,7) to (4,9)
✗ INVALID: (0, 0) - extends to (-1,-1) - out of bounds!
✗ INVALID: (4, 9) - extends to (5,10) - out of bounds!
```

**Size 4 Ships** (occupy 5×5 area, center ±2):
```
Valid centers: X[2-2], Y[2-7]

✓ VALID:   (2, 2) - occupies (0,0) to (4,4)
✓ VALID:   (2, 5) - occupies (0,3) to (4,7)
✓ VALID:   (2, 7) - occupies (0,5) to (4,9)
✗ INVALID: (1, 2) - extends to (-1,0) - out of bounds!
✗ INVALID: (3, 2) - extends to (5,0) - crosses into PlayerB!
✗ INVALID: (2, 1) - extends to (0,-1) - out of bounds!
```

#### PlayerB Territory (X[5-9], Y[0-9])

**Size 2 Ships** (occupy 3×3 area, center ±1):
```
Valid centers: X[6-8], Y[1-8]

✓ VALID:   (6, 1) - occupies (5,0) to (7,2)
✓ VALID:   (7, 5) - occupies (6,4) to (8,6)
✓ VALID:   (8, 8) - occupies (7,7) to (9,9)
✗ INVALID: (5, 1) - extends to (4,0) - crosses into PlayerA!
✗ INVALID: (9, 9) - extends to (10,10) - out of bounds!
```

**Size 4 Ships** (occupy 5×5 area, center ±2):
```
Valid centers: X[7-7], Y[2-7]

✓ VALID:   (7, 2) - occupies (5,0) to (9,4)
✓ VALID:   (7, 5) - occupies (5,3) to (9,7)
✓ VALID:   (7, 7) - occupies (5,5) to (9,9)
✗ INVALID: (6, 2) - extends to (4,0) - crosses into PlayerA!
✗ INVALID: (8, 2) - extends to (10,0) - out of bounds!
```

## Quick Reference Table

### 10×10 Battlefield

| Ship Size | PlayerA Valid Centers    | PlayerB Valid Centers    |
|-----------|--------------------------|--------------------------|
| 2         | X[1-3], Y[1-8]          | X[6-8], Y[1-8]          |
| 4         | X[2], Y[2-7]            | X[7], Y[2-7]            |
| 6         | X[3], Y[3-6]            | X[6], Y[3-6]            |

### 12×12 Battlefield

| Ship Size | PlayerA Valid Centers    | PlayerB Valid Centers    |
|-----------|--------------------------|--------------------------|
| 2         | X[1-4], Y[1-10]         | X[7-10], Y[1-10]        |
| 4         | X[2-3], Y[2-9]          | X[8-9], Y[2-9]          |
| 6         | X[3], Y[3-8]            | X[8], Y[3-8]            |

## Working Examples

### Example 1: 10×10 Battlefield with 3 Size-2 Ships

```java
game.initGame(10);

// All ships size 2, centers at safe positions
game.addShip("SH1", 2, 1, 1, 6, 1);  // Top corners
game.addShip("SH2", 2, 3, 5, 8, 5);  // Middle positions
game.addShip("SH3", 2, 1, 8, 6, 8);  // Bottom corners

game.startGame();
```

### Example 2: 12×12 Battlefield with Mixed Sizes

```java
game.initGame(12);

// Small ships
game.addShip("SH1", 2, 1, 1, 7, 1);   // Size 2 at corners
game.addShip("SH2", 2, 3, 3, 9, 3);   // Size 2 middle-ish

// Larger ships
game.addShip("SH3", 4, 2, 7, 8, 7);   // Size 4 (needs more space)
game.addShip("SH4", 2, 4, 9, 10, 9);  // Size 2 at bottom

game.startGame();
```

### Example 3: 8×8 Battlefield (Smaller Game)

```java
game.initGame(8);

// PlayerA: X[0-3], Y[0-7]
// PlayerB: X[4-7], Y[0-7]
// Only size 2 ships fit safely

game.addShip("SH1", 2, 1, 2, 5, 2);  // Size 2 ships only
game.addShip("SH2", 2, 2, 5, 6, 5);
game.addShip("SH3", 2, 1, 6, 5, 6);

game.startGame();
```

## Common Mistakes to Avoid

### ❌ MISTAKE 1: Forgetting the ±S/2 Extension
```java
// For 10x10 battlefield, PlayerA territory is X[0-4]
game.addShip("SH1", 4, 1, 1, 7, 1);  // ❌ WRONG!
// Ship at (1,1) with size 4 extends from (-1,-1) to (3,3)
// The -1 is out of bounds!
```

**✓ FIX:**
```java
game.addShip("SH1", 4, 2, 2, 7, 2);  // ✓ CORRECT
// Ship at (2,2) with size 4 extends from (0,0) to (4,4)
// All within PlayerA's X[0-4] range
```

### ❌ MISTAKE 2: Using Odd Ship Sizes
```java
game.addShip("SH1", 3, 2, 2, 7, 2);  // ❌ WRONG!
// Odd sizes don't work with center-based placement
```

**✓ FIX:**
```java
game.addShip("SH1", 2, 2, 2, 7, 2);  // ✓ CORRECT (even size)
game.addShip("SH1", 4, 2, 2, 7, 2);  // ✓ CORRECT (even size)
```

### ❌ MISTAKE 3: Placing Ships at Boundary Edges
```java
// For 10x10 battlefield, PlayerA territory is X[0-4], Y[0-9]
game.addShip("SH1", 2, 0, 5, 5, 5);  // ❌ WRONG!
// Center at X=0 with size 2 extends to X=-1 (out of bounds)
```

**✓ FIX:**
```java
game.addShip("SH1", 2, 1, 5, 6, 5);  // ✓ CORRECT
// Center at X=1 with size 2 extends from X=0 to X=2 (within bounds)
```

## Calculation Formula

To check if a ship placement is valid:

```
For ship at center (X, Y) with size S:

Min X occupied = X - S/2
Max X occupied = X + S/2
Min Y occupied = Y - S/2  
Max Y occupied = Y + S/2

For PlayerA (N×N battlefield):
✓ Valid if: Min X >= 0 AND Max X <= (N/2 - 1) AND Min Y >= 0 AND Max Y <= (N - 1)

For PlayerB (N×N battlefield):
✓ Valid if: Min X >= N/2 AND Max X <= (N - 1) AND Min Y >= 0 AND Max Y <= (N - 1)
```

## Tips for Success

1. **Start with smaller ships (size 2)** - they're easier to place
2. **Use center coordinates with buffer** - avoid edges (0, N-1)
3. **For size 2**: Keep centers at least 1 away from boundaries
4. **For size 4**: Keep centers at least 2 away from boundaries
5. **Test with viewBattleField()** before starting the game

## Need Help?

If you get a placement error:
1. Check the error message for territory bounds
2. Calculate: center ± size/2
3. Verify all occupied grids are within bounds
4. Use the quick reference table above

Happy Battleship gaming! 🚢
