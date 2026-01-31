package com.example.picture_publishing_service.services;

import com.example.picture_publishing_service.models.dtos.request.LoginRequest;
import com.example.picture_publishing_service.models.dtos.request.RegisterRequest;

public interface AuthServices {
    String register(RegisterRequest registerRequest);
    String login(LoginRequest loginRequest);
    String logout(String email);
}
