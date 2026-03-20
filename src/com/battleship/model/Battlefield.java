package com.battleship.model;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents the battlefield grid
 */
public class Battlefield {
    private final int size;
    private final String[][] grid;
    private final Set<Point> firedCoordinates;

    public Battlefield(int size) {
        this.size = size;
        this.grid = new String[size][size];
        this.firedCoordinates = new HashSet<>();
        initializeGrid();
    }

    private void initializeGrid() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = "~"; // Water
            }
        }
    }

    public int getSize() {
        return size;
    }

    public Set<Point> getFiredCoordinates() {
        return new HashSet<>(firedCoordinates);
    }

    /**
     * Record a fired coordinate
     */
    public boolean recordFire(Point point) {
        if (firedCoordinates.contains(point)) {
            return false; // Already fired here
        }
        firedCoordinates.add(point);
        return true;
    }

    /**
     * Check if coordinate has been fired at
     */
    public boolean hasBeenFiredAt(Point point) {
        return firedCoordinates.contains(point);
    }

    /**
     * Place a ship marker on the grid for visualization
     */
    public void placeShip(String shipId, Set<Point> occupiedGrids) {
        for (Point point : occupiedGrids) {
            if (isValidPoint(point)) {
                grid[point.getY()][point.getX()] = shipId;
            }
        }
    }

    /**
     * Mark a hit on the grid
     */
    public void markHit(Point point) {
        if (isValidPoint(point)) {
            grid[point.getY()][point.getX()] = "X";
        }
    }

    /**
     * Mark a miss on the grid
     */
    public void markMiss(Point point) {
        if (isValidPoint(point)) {
            if (grid[point.getY()][point.getX()].equals("~")) {
                grid[point.getY()][point.getX()] = "O";
            }
        }
    }

    /**
     * Check if point is within battlefield bounds
     */
    public boolean isValidPoint(Point point) {
        return point.getX() >= 0 && point.getX() < size &&
               point.getY() >= 0 && point.getY() < size;
    }

    /**
     * Display the battlefield
     */
    public String display() {
        StringBuilder sb = new StringBuilder();
        
        // Header with column numbers
        sb.append("   ");
        for (int i = 0; i < size; i++) {
            sb.append(String.format("%3d", i));
        }
        sb.append("\n");
        sb.append("   ");
        for (int i = 0; i < size; i++) {
            sb.append("---");
        }
        sb.append("\n");

        // Grid with row numbers
        for (int y = 0; y < size; y++) {
            sb.append(String.format("%2d|", y));
            for (int x = 0; x < size; x++) {
                String cell = grid[y][x];
                // Truncate long ship names for display
                if (cell.length() > 2) {
                    cell = cell.substring(0, 2);
                }
                sb.append(String.format("%3s", cell));
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}
