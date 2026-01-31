package com.example.picture_publishing_service.services;

import com.example.picture_publishing_service.errors.exceptions.user.UserAlreadyExistException;
import com.example.picture_publishing_service.errors.exceptions.user.UserNotRegisteredException;
import com.example.picture_publishing_service.errors.exceptions.user.UserPasswordNotMatchedException;
import com.example.picture_publishing_service.models.dtos.request.LoginRequest;
import com.example.picture_publishing_service.models.dtos.request.RegisterRequest;
import com.example.picture_publishing_service.models.entities.User;
import com.example.picture_publishing_service.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.example.picture_publishing_service.utiles.Mapper.toUser;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServicesImpl implements AuthServices {

    private final UserRepository userRepository;

    @Override
    public String register(final RegisterRequest registerRequest) {

        if(userRepository.findByEmail(registerRequest.email()).isPresent()){
           throw new UserAlreadyExistException("User Already Registered");
        }

        User user = toUser(registerRequest);
        userRepository.save(user);
        return "User Registered Successfully.-_-";
    }

    @Override
    public String login(final LoginRequest loginRequest) {
       User user = userRepository.findByEmail(loginRequest.email())
                .orElseThrow(()-> new UserNotRegisteredException("User Not Registered"));

        if(user.isLoggedIn()){
            throw new UserAlreadyExistException("User Already Logged In");
        }

        if(!(user.getPassword().equals(loginRequest.password()))){
            throw new UserPasswordNotMatchedException("Email Or Password Not Match");
        }

        user.setLoggedIn(true);
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);

        return "User Login Successfully.-_-";
    }

    @Override
    public String logout(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotRegisteredException("Uer Not Registered"));

        if (!user.isLoggedIn()) {
            throw new UserNotRegisteredException("User Already Logged Out");
        }

        user.setLoggedIn(false);
        userRepository.save(user);

        return "Logged Out Successfully.-_-";
    }
}