package com.example.picture_publishing_service.errors.exceptions.image;

public class ImageStorageException extends RuntimeException {
    public ImageStorageException(String message) {
        super(message);
    }
}
