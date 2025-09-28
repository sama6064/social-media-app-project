package com.project.social_media_app.service;

import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.model.UserImage;
import org.springframework.web.multipart.MultipartFile;

public interface UserImageService {
    UserImage getImageByUserId(Long userId);
    void deleteImageByUserId(Long userId);
    UserImageDetailsResponse saveProfileImage(MultipartFile file, Long userId);
    UserImageDetailsResponse updateImageByUserId(MultipartFile file, Long userId);
}
