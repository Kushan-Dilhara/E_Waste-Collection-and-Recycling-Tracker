package com.ewaste.collectionservice.exception;

/**
 * Thrown when creating something that already exists (e.g. same email). Returned as HTTP 409.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
