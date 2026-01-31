package com.example.picture_publishing_service.models.dtos.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record PendingImageResponse(UUID id, String imgPath, LocalDateTime createAt) {
}
