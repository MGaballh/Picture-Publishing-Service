package com.example.picture_publishing_service.errors.exceptions.user;

public class EmailNotFoundException extends RuntimeException {
    public EmailNotFoundException(String message) {
        super(message);
    }
}
