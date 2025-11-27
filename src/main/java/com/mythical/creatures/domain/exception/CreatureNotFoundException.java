package com.mythical.creatures.domain.exception;

/**
 * Exception thrown when a creature is not found
 */
public class CreatureNotFoundException extends RuntimeException {
    
    public CreatureNotFoundException(String message) {
        super(message);
    }
}
