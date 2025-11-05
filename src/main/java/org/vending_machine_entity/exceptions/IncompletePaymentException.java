package org.vending_machine_entity.exceptions;

public class IncompletePaymentException extends RuntimeException {
    public IncompletePaymentException(String s) {
        super(s);
    }
}
