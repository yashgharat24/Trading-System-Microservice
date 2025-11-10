package com.example.traders.exception;

public class TraderNotFoundException extends RuntimeException {
    public TraderNotFoundException(String message) {
        super(message);
    }
}
