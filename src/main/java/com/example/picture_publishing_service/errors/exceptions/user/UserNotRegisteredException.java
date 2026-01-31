package com.example.picture_publishing_service.errors.exceptions.user;

public class UserNotRegisteredException extends RuntimeException {
    public UserNotRegisteredException(String message) {
        super(message);
    }
}
