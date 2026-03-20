package com.battleship.strategy;

import com.battleship.model.Point;
import com.battleship.model.Player;
import java.util.Set;

/**
 * Strategy interface for firing missiles (Strategy Pattern)
 * Allows for different firing strategies to be implemented
 */
public interface FireStrategy {
    /**
     * Generate a target coordinate for firing
     * 
     * @param opponent The opponent player
     * @param firedCoordinates Set of already fired coordinates
     * @param battlefieldSize Size of the battlefield
     * @return Target point for missile
     */
    Point generateTarget(Player opponent, Set<Point> firedCoordinates, int battlefieldSize);
}
