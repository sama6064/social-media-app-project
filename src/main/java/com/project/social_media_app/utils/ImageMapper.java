package com.project.social_media_app.utils;

import com.project.social_media_app.dto.response.PostImageDetailsResponse;
import com.project.social_media_app.dto.response.UserImageDetailsResponse;
import com.project.social_media_app.model.PostImage;
import com.project.social_media_app.model.UserImage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImageMapper {

    public UserImageDetailsResponse imageToDto(UserImage image) {
        UserImageDetailsResponse dto = new UserImageDetailsResponse();
        String downloadUrl = "/users/images/image?userId="+image.getUser().getId();
        dto.setImageName(image.getFileName());
        dto.setImageId(image.getId());
        dto.setDownloadUrl(downloadUrl);
        return dto;
    }

    public PostImageDetailsResponse imageToDto(PostImage image) {
        PostImageDetailsResponse dto = new PostImageDetailsResponse();
        String downloadUrl = "/posts/images/image/"+image.getId();
        dto.setDownloadUrl(downloadUrl);
        dto.setImageName(image.getFileName());
        dto.setImageId(image.getId());
        return dto;
    }

    public List<PostImageDetailsResponse> imageToDto(List<PostImage> images){
        return images.stream()
                .map(this::imageToDto)
                .toList();
    }
}
