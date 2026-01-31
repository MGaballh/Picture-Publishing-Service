package com.example.picture_publishing_service.controllers;

import com.example.picture_publishing_service.models.dtos.request.LoginRequest;
import com.example.picture_publishing_service.models.dtos.request.RegisterRequest;
import com.example.picture_publishing_service.services.AuthServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth/")
@RequiredArgsConstructor
public class AuthController {

    private final AuthServices authServices;

    @PostMapping("register")
    public ResponseEntity<String> register(@Valid @RequestBody final RegisterRequest registerRequest){
        String message = authServices.register(registerRequest);
        return ResponseEntity.ok(message);
    }

    @PostMapping("login")
    public ResponseEntity<String> login(@RequestBody final LoginRequest loginRequest){
        String message = authServices.login(loginRequest);
        return ResponseEntity.ok(message);
    }

    @PostMapping("logout/{email}")
    public ResponseEntity<String> logout(@PathVariable final String email){
        String message = authServices.logout(email);
        return ResponseEntity.ok(message);
    }
}
