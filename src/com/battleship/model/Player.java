package com.battleship.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a player in the game
 */
public class Player {
    private final String name;
    private final List<Ship> fleet;
    private final int minX;
    private final int maxX;
    private final int minY;
    private final int maxY;

    public Player(String name, int minX, int maxX, int minY, int maxY) {
        this.name = name;
        this.fleet = new ArrayList<>();
        this.minX = minX;
        this.maxX = maxX;
        this.minY = minY;
        this.maxY = maxY;
    }

    public String getName() {
        return name;
    }

    public List<Ship> getFleet() {
        return new ArrayList<>(fleet);
    }

    public int getMinX() {
        return minX;
    }

    public int getMaxX() {
        return maxX;
    }

    public int getMinY() {
        return minY;
    }

    public int getMaxY() {
        return maxY;
    }

    /**
     * Add a ship to player's fleet
     */
    public void addShip(Ship ship) {
        fleet.add(ship);
    }

    /**
     * Check if all ships are destroyed
     */
    public boolean hasLost() {
        return fleet.stream().allMatch(Ship::isDestroyed);
    }

    /**
     * Get ship hit at given point
     */
    public Ship getShipAt(Point point) {
        return fleet.stream()
                .filter(ship -> !ship.isDestroyed())
                .filter(ship -> ship.isHitAt(point))
                .findFirst()
                .orElse(null);
    }

    /**
     * Check if point is within this player's territory
     */
    public boolean isInTerritory(Point point) {
        return point.getX() >= minX && point.getX() <= maxX &&
               point.getY() >= minY && point.getY() <= maxY;
    }

    /**
     * Get count of active (non-destroyed) ships
     */
    public int getActiveShipsCount() {
        return (int) fleet.stream().filter(ship -> !ship.isDestroyed()).count();
    }

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", ships=" + fleet.size() +
                ", activeShips=" + getActiveShipsCount() +
                '}';
    }
}
