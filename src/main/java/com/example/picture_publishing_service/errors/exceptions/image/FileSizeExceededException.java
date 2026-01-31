package com.example.picture_publishing_service.errors.exceptions.image;

public class FileSizeExceededException extends RuntimeException {
    public FileSizeExceededException(String message) {
        super(message);
    }
}
