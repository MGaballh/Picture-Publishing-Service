package com.example.picture_publishing_service.services;

import com.example.picture_publishing_service.errors.exceptions.image.ImageStorageException;
import com.example.picture_publishing_service.errors.exceptions.user.EmailNotFoundException;
import com.example.picture_publishing_service.errors.exceptions.image.ImageNotFoundException;
import com.example.picture_publishing_service.models.dtos.request.ImageUploadRequest;
import com.example.picture_publishing_service.models.dtos.response.ImageDetailsResponse;
import com.example.picture_publishing_service.models.dtos.response.PendingImageResponse;
import com.example.picture_publishing_service.models.entities.Image;
import com.example.picture_publishing_service.models.entities.User;
import com.example.picture_publishing_service.models.enums.ImageStatus;
import com.example.picture_publishing_service.repositories.ImageRepository;
import com.example.picture_publishing_service.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.example.picture_publishing_service.utiles.ImageUtils.generateImageUrl;
import static com.example.picture_publishing_service.utiles.ImageUtils.validateImage;
import static com.example.picture_publishing_service.utiles.Mapper.toImage;

@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService{

    private final ImageRepository imageRepository;
    private final UserRepository userRepository;

    @Override
    public List<String> getAcceptedPictures() {
        return imageRepository.findByStatus(ImageStatus.ACCEPTED)
                .stream()
                .map(Image::getPublicUrl)
                .toList();
    }

    @Override
    public Image getImageByPath(final String url) {
        return imageRepository.findByPublicUrl(url)
                .orElseThrow(() -> new ImageNotFoundException("Image Not Found"));
    }

   @Override
   public String uploadImage(final ImageUploadRequest imageUploadRequest) {

       User user = userRepository.findByEmail(imageUploadRequest.getEmail())
               .orElseThrow(() -> new EmailNotFoundException("Email Is Wrong Try Another One So Cannot Upload Image"));

       MultipartFile file = imageUploadRequest.getFile();

       validateImage(file);

       String originalName = file.getOriginalFilename();
       String extension = originalName.substring(originalName.lastIndexOf("."));
       String filename = UUID.randomUUID() + extension;

       String projectPath = System.getProperty("user.dir");
       File destination = new File(projectPath + "/uploads/" + filename);

       destination.getParentFile().mkdirs();

       try {
           Files.copy(file.getInputStream(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
       } catch (IOException e) {
           throw new ImageStorageException("Failed to store image: " + e.getMessage());
       }

       Image image = toImage(
               imageUploadRequest,
               user,
               destination.getAbsolutePath()
       );

       imageRepository.save(image);
       return "Image uploaded successfully";
   }

    @Override
    public List<PendingImageResponse> returnAllPendingImage() {
        List<Image> pendingImages = imageRepository.findByStatus(ImageStatus.PENDING);

        return pendingImages.stream()
                .map(img -> new PendingImageResponse(
                        img.getId(),
                        img.getImagePath(),
                        img.getUploadedAt()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public ImageDetailsResponse imageDetails(final UUID id) {
       Image image =  imageRepository.findById(id)
               .orElseThrow(() -> new ImageNotFoundException("Image Not Found"));
       return new ImageDetailsResponse(image.getId(),image.getStatus(),image.getUploadedAt());
    }

    @Override
    public String acceptImage(UUID id) {
        Image image = imageRepository.findById(id)
                .orElseThrow(() -> new ImageNotFoundException("Image not found"));

        image.setStatus(ImageStatus.ACCEPTED);
        image.setPublicUrl(generateImageUrl(image));
        imageRepository.save(image);

        return image.getPublicUrl();
    }

    @Override
    public void rejectImage(UUID id) {
        Image image = imageRepository.findById(id)
                .orElseThrow(() -> new ImageNotFoundException("Image not found"));

        image.setStatus(ImageStatus.REJECTED);
        imageRepository.save(image);
    }
}
