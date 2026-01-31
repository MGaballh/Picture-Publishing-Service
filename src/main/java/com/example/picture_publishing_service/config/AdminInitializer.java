package com.example.picture_publishing_service.config;

import com.example.picture_publishing_service.models.entities.User;
import com.example.picture_publishing_service.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class AdminInitializer implements ApplicationRunner {

    private final UserRepository userRepository;

    @Override
    public void run(ApplicationArguments args) {

        if (!userRepository.existsByEmail("admin@gmail.com")) {

            User admin = User.builder()
                    .username("admin")
                    .email("admin@gmail.com")
                    .password("admin123")
                    .role(User.Role.ADMIN)
                    .isLoggedIn(false)
                    .build();

            userRepository.save(admin);

            log.trace("Admin user created");
        }
    }
}
