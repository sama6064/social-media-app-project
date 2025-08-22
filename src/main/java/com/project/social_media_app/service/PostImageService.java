package com.project.social_media_app.service;

import com.project.social_media_app.dto.response.PostImageDetailsResponse;
import com.project.social_media_app.dto.response.PostImageResponse;
import com.project.social_media_app.model.PostImage;
import org.springframework.web.multipart.MultipartFile;

import java.sql.SQLException;
import java.util.List;

public interface PostImageService {

    PostImageResponse findById(Long imageId) throws SQLException;

    List<PostImageDetailsResponse> savePostImages(List<MultipartFile> files, Long postId,Long userId);
}
