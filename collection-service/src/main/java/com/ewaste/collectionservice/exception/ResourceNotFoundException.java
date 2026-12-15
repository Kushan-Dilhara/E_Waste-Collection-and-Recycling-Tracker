package com.ewaste.collectionservice.exception;

/**
 * Thrown when a record does not exist. Returned to the client as HTTP 404.
 * Example: throw new ResourceNotFoundException("Device", 42L);
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resourceName, Long id) {
        super(resourceName + " with id " + id + " was not found");
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
