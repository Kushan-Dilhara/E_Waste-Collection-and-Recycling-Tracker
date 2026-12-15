package com.ewaste.collectionservice.exception;

/**
 * Thrown when a request breaks a business rule (e.g. a pickup slot is full,
 * or a recycler does not accept batteries). Returned as HTTP 400.
 */
public class BusinessRuleException extends RuntimeException {

    public BusinessRuleException(String message) {
        super(message);
    }
}
