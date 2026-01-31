package com.example.picture_publishing_service.errors.exceptions.image;

public class InvalidImageTypeException extends RuntimeException {
    public InvalidImageTypeException(String message) {
        super(message);
    }
}
