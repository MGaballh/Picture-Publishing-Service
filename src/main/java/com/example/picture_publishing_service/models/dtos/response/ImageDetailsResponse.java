package com.example.picture_publishing_service.models.dtos.response;

import com.example.picture_publishing_service.models.enums.ImageStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record ImageDetailsResponse(UUID id, ImageStatus imageStatus, LocalDateTime localDateTime) {
}
