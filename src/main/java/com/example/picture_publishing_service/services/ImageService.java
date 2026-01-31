package com.example.picture_publishing_service.services;

import com.example.picture_publishing_service.models.dtos.request.ImageUploadRequest;
import com.example.picture_publishing_service.models.dtos.response.ImageDetailsResponse;
import com.example.picture_publishing_service.models.dtos.response.PendingImageResponse;
import com.example.picture_publishing_service.models.entities.Image;

import java.util.List;
import java.util.UUID;

public interface ImageService {
    List<String> getAcceptedPictures();
    Image getImageByPath(String url);
    String uploadImage(ImageUploadRequest imageUploadRequest);
    List<PendingImageResponse> returnAllPendingImage();
    ImageDetailsResponse imageDetails(UUID id);
    String acceptImage(UUID id);
    void rejectImage(UUID id);
}
