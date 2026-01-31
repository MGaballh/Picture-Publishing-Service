package com.example.picture_publishing_service.errors.exceptions.user;

public class UserPasswordNotMatchedException extends RuntimeException {
    public UserPasswordNotMatchedException(String message) {
        super(message);
    }
}
