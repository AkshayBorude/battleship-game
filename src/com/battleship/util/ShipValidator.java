package com.battleship.util;

import com.battleship.exception.InvalidShipPlacementException;
import com.battleship.model.Player;
import com.battleship.model.Ship;

/**
 * Utility class for validating ship placements
 * Single Responsibility: Only handles ship validation logic
 */
public class ShipValidator {

    /**
     * Validate if ship can be placed for a player
     */
    public static void validateShipPlacement(Ship ship, Player player) {
        // Check if ship is within player's territory
        if (!ship.isWithinBounds(player.getMinX(), player.getMaxX(), 
                                 player.getMinY(), player.getMaxY())) {
            throw new InvalidShipPlacementException(
                "Ship " + ship.getId() + " is outside " + player.getName() + "'s territory. " +
                "Territory bounds: X[" + player.getMinX() + "-" + player.getMaxX() + "], " +
                "Y[" + player.getMinY() + "-" + player.getMaxY() + "]"
            );
        }
        // Check if ship overlaps with existing ships
        for (Ship existingShip : player.getFleet()) {
            if (ship.overlapsWith(existingShip)) {
                throw new InvalidShipPlacementException(
                    "Ship " + ship.getId() + " overlaps with existing ship " + 
                    existingShip.getId() + " for " + player.getName()
                );
            }
        }
    }

    /**
     * Validate ship properties
     */
    public static void validateShipProperties(String id, int size, int x, int y, int battlefieldSize) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidShipPlacementException("Ship ID cannot be null or empty");
        }
        if (size <= 0) {
            throw new InvalidShipPlacementException("Ship size must be positive");
        }
        if (size % 2 != 0) {
            throw new InvalidShipPlacementException(
                "Ship size must be even for square placement with center coordinate"
            );
        }
        if (x < 0 || x >= battlefieldSize || y < 0 || y >= battlefieldSize) {
            throw new InvalidShipPlacementException(
                "Ship center coordinates must be within battlefield bounds [0-" + 
                (battlefieldSize - 1) + "]"
            );
        }
    }
}
