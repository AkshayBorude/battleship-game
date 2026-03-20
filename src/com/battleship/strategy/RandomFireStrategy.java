package com.battleship.strategy;

import com.battleship.model.Point;
import com.battleship.model.Player;
import java.util.Random;
import java.util.Set;

/**
 * Random coordinate fire strategy
 * Fires missiles at random coordinates within opponent's territory
 */
public class RandomFireStrategy implements FireStrategy {
    private final Random random;

    public RandomFireStrategy() {
        this.random = new Random();
    }

    public RandomFireStrategy(long seed) {
        this.random = new Random(seed);
    }

    @Override
    public Point generateTarget(Player opponent, Set<Point> firedCoordinates, int battlefieldSize) {
        Point target;
        int maxAttempts = battlefieldSize * battlefieldSize * 2; // Safety limit
        int attempts = 0;

        do {
            int x = random.nextInt(opponent.getMaxX() - opponent.getMinX() + 1) + opponent.getMinX();
            int y = random.nextInt(opponent.getMaxY() - opponent.getMinY() + 1) + opponent.getMinY();
            target = new Point(x, y);
            attempts++;

            if (attempts > maxAttempts) {
                // Fallback: find first unfired coordinate
                target = findFirstUnfiredCoordinate(opponent, firedCoordinates);
                break;
            }
        } while (firedCoordinates.contains(target));

        return target;
    }

    private Point findFirstUnfiredCoordinate(Player opponent, Set<Point> firedCoordinates) {
        for (int x = opponent.getMinX(); x <= opponent.getMaxX(); x++) {
            for (int y = opponent.getMinY(); y <= opponent.getMaxY(); y++) {
                Point point = new Point(x, y);
                if (!firedCoordinates.contains(point)) {
                    return point;
                }
            }
        }
        // Should never reach here in normal gameplay
        return new Point(opponent.getMinX(), opponent.getMinY());
    }
}
