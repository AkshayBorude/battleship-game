package com.battleship.exception;

/**
 * Exception thrown when game operation is invalid
 */
public class InvalidGameOperationException extends RuntimeException {
    public InvalidGameOperationException(String message) {
        super(message);
    }
}
