package org.barakholka.exception;

public class BarakhloAlreadyExistsException extends RuntimeException {
    public BarakhloAlreadyExistsException(String message) {
        super(message);
    }
}