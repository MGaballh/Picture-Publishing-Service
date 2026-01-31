package com.example.picture_publishing_service.errors.response;

public record ErrorResponse(String message, int code, String timestamp) {
}
