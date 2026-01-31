package com.example.picture_publishing_service.errors.exceptions.image;

public class EmptyFileException extends RuntimeException {
    public EmptyFileException(String message) {
        super(message);
    }
}
