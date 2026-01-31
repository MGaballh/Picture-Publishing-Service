package com.example.picture_publishing_service.utiles;

import com.example.picture_publishing_service.errors.exceptions.image.EmptyFileException;
import com.example.picture_publishing_service.errors.exceptions.image.FileSizeExceededException;
import com.example.picture_publishing_service.errors.exceptions.image.InvalidImageTypeException;
import com.example.picture_publishing_service.models.entities.Image;
import org.springframework.web.multipart.MultipartFile;

public final class ImageUtils {
    private ImageUtils(){
        throw new RuntimeException("Cannot be take object from this final class!!");
    }

    public static void validateImage(MultipartFile file) {

        if (file.isEmpty()) {
            throw new EmptyFileException("Image file is empty");
        }

        if (file.getSize() > 2 * 1024 * 1024) {
            throw new FileSizeExceededException("Image size must be less than 2MB");
        }

        String contentType = file.getContentType();
        if (contentType == null ||
                (!contentType.equalsIgnoreCase("image/jpeg") &&
                        !contentType.equalsIgnoreCase("image/jpg") &&
                        !contentType.equalsIgnoreCase("image/png") &&
                        !contentType.equalsIgnoreCase("image/gif"))) {
            throw new InvalidImageTypeException("Only JPG, PNG, GIF images are allowed");
        }
    }

    public static String generateImageUrl(Image image) {
        return "http://localhost:8081/images/" + image.getId();
    }

}
