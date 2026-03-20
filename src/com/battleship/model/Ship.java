package com.battleship.model;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a ship in the battlefield
 */
public class Ship {
    private final String id;
    private final int size;
    private final Point center;
    private final Set<Point> occupiedGrids;
    private boolean destroyed;

    public Ship(String id, int size, Point center) {
        this.id = id;
        this.size = size;
        this.center = center;
        this.occupiedGrids = new HashSet<>();
        this.destroyed = false;
        calculateOccupiedGrids();
    }

    /**
     * Calculate all grids occupied by this ship based on center and size
     * Ship is square shaped with center at (x, y) and size s
     * Corners are at (x-s/2, y-s/2), (x+s/2, y-s/2), (x-s/2, y+s/2), (x+s/2, y+s/2)
     */
    private void calculateOccupiedGrids() {
        int halfSize = size / 2;
        int startX = center.getX() - halfSize;
        int startY = center.getY() - halfSize;
        int endX = center.getX() + halfSize;
        int endY = center.getY() + halfSize;

        for (int x = startX; x <= endX; x++) {
            for (int y = startY; y <= endY; y++) {
                occupiedGrids.add(new Point(x, y));
            }
        }
    }

    public String getId() {
        return id;
    }

    public int getSize() {
        return size;
    }

    public Point getCenter() {
        return center;
    }

    public Set<Point> getOccupiedGrids() {
        return new HashSet<>(occupiedGrids);
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Check if this ship is hit by a missile at given point
     */
    public boolean isHitAt(Point point) {
        return occupiedGrids.contains(point);
    }

    /**
     * Check if this ship overlaps with another ship
     */
    public boolean overlapsWith(Ship other) {
        for (Point point : this.occupiedGrids) {
            if (other.occupiedGrids.contains(point)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if ship is within battlefield bounds
     */
    public boolean isWithinBounds(int minX, int maxX, int minY, int maxY) {
        for (Point point : occupiedGrids) {
            if (point.getX() < minX || point.getX() > maxX ||
                point.getY() < minY || point.getY() > maxY) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return "Ship{" +
                "id='" + id + '\'' +
                ", size=" + size +
                ", center=" + center +
                ", destroyed=" + destroyed +
                '}';
    }
}
