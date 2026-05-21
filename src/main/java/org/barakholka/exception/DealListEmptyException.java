package org.barakholka.exception;

public class DealListEmptyException extends RuntimeException {
    public DealListEmptyException(String message) {
        super(message);
    }
}
