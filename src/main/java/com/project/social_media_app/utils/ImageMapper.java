package com.project.social_media_app.utils;

import com.project.social_media_app.dto.response.PostImageDetailsResponse;
import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.model.PostImage;
import com.project.social_media_app.model.UserImage;
import org.springframework.stereotype.Service;

@Service
public class ImageMapper {

    public UserImageDetailsResponse imageToDto(UserImage image) {
        UserImageDetailsResponse dto = new UserImageDetailsResponse();
        dto.setImageName(image.getFileName());
        dto.setImageId(image.getId());
        dto.setUserId(image.getUser().getId());
        return dto;
    }

    public PostImageDetailsResponse imageToDto(PostImage image) {
        PostImageDetailsResponse dto = new PostImageDetailsResponse();
        dto.setImageName(image.getFileName());
        dto.setImageId(image.getId());
        dto.setPostId(image.getPost().getId());
        return dto;
    }
}
