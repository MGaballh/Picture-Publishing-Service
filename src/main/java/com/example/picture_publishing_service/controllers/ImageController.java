package com.example.picture_publishing_service.controllers;

import com.example.picture_publishing_service.models.dtos.request.ImageUploadRequest;
import com.example.picture_publishing_service.models.dtos.response.ImageDetailsResponse;
import com.example.picture_publishing_service.models.dtos.response.PendingImageResponse;
import com.example.picture_publishing_service.models.entities.Image;
import com.example.picture_publishing_service.services.ImageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("image/")
public class ImageController {

    private final ImageService imageService;

    @GetMapping("accepted")
    public List<String> getAcceptedPictures(){
        return imageService.getAcceptedPictures();
    }

    @GetMapping("getImageByPath")
    public ResponseEntity<Image> getImageByPath(@RequestParam final String url){
        Image image = imageService.getImageByPath(url);
        return ResponseEntity.ok(image);
    }

    @PostMapping(
            value = "uploadImage",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> uploadImage(@Valid @ModelAttribute  final ImageUploadRequest imageUploadRequest){
        String succeedMessage = imageService.uploadImage(imageUploadRequest);
        return ResponseEntity.ok(succeedMessage);
    }

    @GetMapping("allPending")
    public ResponseEntity<List<PendingImageResponse>> returnPendingImages() {
        List<PendingImageResponse> pendingImages = imageService.returnAllPendingImage();
        return ResponseEntity.ok(pendingImages);
    }

    @GetMapping("imageDetails")
    public ResponseEntity<ImageDetailsResponse> returnImageDetails(@RequestParam UUID id) {
        return ResponseEntity.ok(imageService.imageDetails(id));
    }

    @PostMapping("accept/{id}")
    public ResponseEntity<String> acceptImage(@PathVariable UUID id) {
        String imageUrl = imageService.acceptImage(id);
        return ResponseEntity.ok(imageUrl);
    }

    public ResponseEntity<Void> rejectImage(@PathVariable UUID id){
        imageService.rejectImage(id);
        return ResponseEntity.noContent().build();
    }
}
