package com.battleship.exception;

/**
 * Exception thrown when ship placement is invalid
 */
public class InvalidShipPlacementException extends RuntimeException {
    public InvalidShipPlacementException(String message) {
        super(message);
    }
}
