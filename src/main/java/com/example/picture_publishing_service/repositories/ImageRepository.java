package com.example.picture_publishing_service.repositories;

import com.example.picture_publishing_service.models.entities.Image;
import com.example.picture_publishing_service.models.enums.ImageStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ImageRepository extends JpaRepository<Image, UUID> {
    List<Image> findByStatus(ImageStatus imageStatus);
    Optional<Image> findByPublicUrl(String url);
}
