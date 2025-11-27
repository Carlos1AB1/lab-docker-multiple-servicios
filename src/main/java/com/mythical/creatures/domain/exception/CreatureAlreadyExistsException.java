package com.mythical.creatures.domain.exception;

/**
 * Exception thrown when trying to create a creature that already exists
 */
public class CreatureAlreadyExistsException extends RuntimeException {
    
    public CreatureAlreadyExistsException(String message) {
        super(message);
    }
}
