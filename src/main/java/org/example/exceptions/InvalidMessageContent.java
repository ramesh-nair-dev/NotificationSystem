package org.example.exceptions;

public class InvalidMessageContent extends RuntimeException {
    public InvalidMessageContent(String message) {
        super(message);
    }
}
