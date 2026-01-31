package com.example.picture_publishing_service.utiles;

import com.example.picture_publishing_service.models.dtos.request.ImageUploadRequest;
import com.example.picture_publishing_service.models.dtos.request.RegisterRequest;
import com.example.picture_publishing_service.models.entities.Image;
import com.example.picture_publishing_service.models.entities.User;
import com.example.picture_publishing_service.models.enums.ImageStatus;

import java.time.LocalDateTime;

public final class Mapper {
    private Mapper(){
        throw new RuntimeException("Cannot be take object from this final class!!");
    }

    public static User toUser(final RegisterRequest registerRequest){
        return User.builder()
                .username(registerRequest.username())
                .email(registerRequest.email())
                .password(registerRequest.password())
                .role(User.Role.USER)
                .build();
    }

    public static Image toImage(final ImageUploadRequest imageUploadRequest, User user,String savedFilePath){
        return Image.builder()
                .user(user)
                .imagePath(savedFilePath)
                .uploadedAt(LocalDateTime.now())
                .status(ImageStatus.PENDING)
                .build();
    }
}
