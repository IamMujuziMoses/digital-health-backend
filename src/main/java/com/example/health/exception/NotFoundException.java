package com.example.health.exception;


/**
 * @author Mujuzi Moses
 *
 * A simple custom exception used when a requested resource
 * (e.g., Patient or Encounter) cannot be found.
 */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}
