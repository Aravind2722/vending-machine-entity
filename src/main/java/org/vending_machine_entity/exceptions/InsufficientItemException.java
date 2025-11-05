package org.vending_machine_entity.exceptions;

public class InsufficientItemException extends RuntimeException {
    public InsufficientItemException(String message) {
        super(message);
    }
}
