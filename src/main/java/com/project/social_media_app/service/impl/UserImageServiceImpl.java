package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.User;
import com.project.social_media_app.model.UserImage;
import com.project.social_media_app.repository.UserImageRepository;
import com.project.social_media_app.service.UserImageService;
import com.project.social_media_app.service.UserService;
import com.project.social_media_app.utils.ImageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.SQLException;

@Service
@RequiredArgsConstructor
public class UserImageServiceImpl implements UserImageService {
    private final UserImageRepository userImageRepository;
    private final UserService userService;
    private final ImageMapper imageMapper;


    @Override
    public UserImage getImageByUserId(Long userId) {
        return userImageRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.IMAGE_NOT_FOUND));
    }

    @Override
    public void deleteImageByUserId(Long userId) {
        userImageRepository.findByUserId(userId)
                .ifPresentOrElse(
                        userImageRepository::delete,
                        () -> {
                            throw new BusinessException(ErrorCode.IMAGE_NOT_FOUND);
                        });
    }

    @Override
    public UserImageDetailsResponse saveProfileImage(MultipartFile file, Long userId) {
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
        } catch (IOException | SQLException e) {
            throw new BusinessException(ErrorCode.UPLOAD_IMAGE_FAILED);
        }
        return userImageDetailsResponse;
    }

    @Override
    public UserImageDetailsResponse updateImageByUserId(MultipartFile file, Long userId) {
        UserImage userImage = this.getImageByUserId(userId);
        UserImageDetailsResponse userImageDetailsResponse;
        try {
            userImage.setFileType(file.getContentType());
            userImage.setFileName(file.getOriginalFilename());
            userImage.setImage(new SerialBlob(file.getBytes()));
            UserImage savedUserImage = userImageRepository.save(userImage);
            userImageDetailsResponse = imageMapper.imageToDto(savedUserImage);
        } catch (IOException | SQLException e) {
            throw new BusinessException(ErrorCode.UPLOAD_IMAGE_FAILED);
        }
        return userImageDetailsResponse;
    }
}
