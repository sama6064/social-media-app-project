package com.project.social_media_app.service;

import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.dto.response.UserImageResponse;
import com.project.social_media_app.model.UserImage;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.sql.SQLException;

public interface UserImageService {
    UserImageResponse getImageByUserId(Long userId) throws SQLException;
    void deleteImageByUserId(Long userId);
    UserImageDetailsResponse saveProfileImage(MultipartFile file, Long userId);
    UserImageDetailsResponse updateImageByUserId(MultipartFile file, Long userId) throws SQLException;
}
