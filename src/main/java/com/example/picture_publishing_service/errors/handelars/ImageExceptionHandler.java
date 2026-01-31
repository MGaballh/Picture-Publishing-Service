package com.example.picture_publishing_service.errors.handelars;

import com.example.picture_publishing_service.errors.exceptions.image.*;
import com.example.picture_publishing_service.errors.exceptions.user.EmailNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class ImageExceptionHandler {

    @ExceptionHandler(ImageNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleImageNotFound(ImageNotFoundException e) {
        log.warn("Image not found");
        Map<String, String> error = new HashMap<>();
        error.put("error", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(EmailNotFoundException.class)
    public ResponseEntity<String> handleEmailNotFoundException(EmailNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

    @ExceptionHandler({
            EmptyFileException.class,
            InvalidImageTypeException.class,
            FileSizeExceededException.class,
            ImageStorageException.class
    })
    public ResponseEntity<String> handleImageErrors(RuntimeException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
