package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.dto.response.UserImageResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.User;
import com.project.social_media_app.model.UserImage;
import com.project.social_media_app.repository.UserImageRepository;
import com.project.social_media_app.service.UserImageService;
import com.project.social_media_app.service.UserService;
import com.project.social_media_app.utils.ImageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserImageServiceImpl implements UserImageService {
    private static final List<String> ALLOWED_IMAGE_TYPES = Arrays.asList(
            "image/jpeg",
            "image/png",
            "image/bmp",
            "image/webp",
            "image/svg+xml"
    );
    private final UserImageRepository userImageRepository;
    private final UserService userService;
    private final ImageMapper imageMapper;


    @Override
    public UserImageResponse getImageByUserId(Long userId) throws SQLException {
        UserImage userImage = userImageRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.IMAGE_NOT_FOUND));
        ByteArrayResource resource = new ByteArrayResource(userImage.getImage().getBytes(1, (int) userImage.getImage().length()));
        return UserImageResponse.builder()
                .resource(resource)
                .userImage(userImage)
                .build();
    }

    @Override
    public void deleteImageByUserId(Long userId) {
        UserImage image = userImageRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.IMAGE_NOT_FOUND));
        User user = image.getUser();
        user.setUserImage(null);
        if (userImageRepository.findByUserId(userId).isPresent()) {
            throw new BusinessException(ErrorCode.IMAGE_DELETE_FAILED);
        }
    }

    @Override
    public UserImageDetailsResponse saveProfileImage(MultipartFile file, Long userId) {
        if (file.getContentType() == null || !ALLOWED_IMAGE_TYPES.contains(file.getContentType())) {
            throw new BusinessException(ErrorCode.IMAGE_TYPE_NOT_SUPPORTED);
        }
        User user = userService.findById(userId);
        UserImageDetailsResponse userImageDetailsResponse;
        try {
            UserImage image = UserImage.builder()
                    .fileName(file.getOriginalFilename())
                    .fileType(file.getContentType())
                    .image(new SerialBlob(file.getBytes()))
                    .user(user)
                    .build();

            userImageRepository.save(image);
            userImageDetailsResponse = imageMapper.imageToDto(image);
            image.setDownloadUrl(userImageDetailsResponse.getDownloadUrl());
            userImageRepository.save(image);
        } catch (IOException | SQLException e) {
            throw new BusinessException(ErrorCode.UPLOAD_IMAGE_FAILED);
        }
        return userImageDetailsResponse;
    }

    @Override
    public UserImageDetailsResponse updateImageByUserId(MultipartFile file, Long userId) {
        if (file.getContentType() == null || !ALLOWED_IMAGE_TYPES.contains(file.getContentType())) {
            throw new BusinessException(ErrorCode.IMAGE_TYPE_NOT_SUPPORTED);
        }
        UserImage userImage = userImageRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.IMAGE_NOT_FOUND));
        UserImageDetailsResponse userImageDetailsResponse;
        try {
            userImage.setFileType(file.getContentType());
            userImage.setFileName(file.getOriginalFilename());
            userImage.setImage(new SerialBlob(file.getBytes()));
            UserImage savedImage = userImageRepository.save(userImage);
            userImageDetailsResponse = imageMapper.imageToDto(savedImage);
        } catch (IOException | SQLException e) {
            throw new BusinessException(ErrorCode.UPLOAD_IMAGE_FAILED);
        }
        return userImageDetailsResponse;
    }
}
