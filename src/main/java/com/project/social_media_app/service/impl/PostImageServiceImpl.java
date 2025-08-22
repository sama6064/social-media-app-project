package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.response.PostImageDetailsResponse;
import com.project.social_media_app.dto.response.PostImageResponse;
import com.project.social_media_app.dto.response.UserImageResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.PostImage;
import com.project.social_media_app.model.User;
import com.project.social_media_app.model.UserImage;
import com.project.social_media_app.repository.PostImageRepository;
import com.project.social_media_app.repository.PostRepository;
import com.project.social_media_app.service.PostImageService;
import com.project.social_media_app.utils.ImageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PostImageServiceImpl implements PostImageService {
    private final PostImageRepository postImageRepository;
    private final PostRepository postRepository;
    private final ImageMapper imageMapper;

    @Override
    public PostImageResponse findById(Long imageId) throws SQLException {
        PostImage postImage = postImageRepository.findById(imageId)
                .orElseThrow(() -> new BusinessException(ErrorCode.IMAGE_NOT_FOUND));
        ByteArrayResource resource = new ByteArrayResource(postImage.getImage().getBytes(1, (int) postImage.getImage().length()));
        return PostImageResponse.builder()
                .resource(resource)
                .postImage(postImage)
                .build();
    }


    @Override
    public List<PostImageDetailsResponse> savePostImages(List<MultipartFile> files, Long postId,Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
        if (!post.getUser().getId().equals(userId)){
            throw new BusinessException(ErrorCode.BAD_CREDENTIALS,"You Can't put images in %s posts!"
                    .formatted(post.getUser().getFullName()));
        }
        List<PostImageDetailsResponse> responses = new ArrayList<>();
        for (MultipartFile file : files) {
            try {
                PostImage postImage = PostImage.builder()
                        .fileName(file.getOriginalFilename())
                        .fileType(file.getContentType())
                        .image(new SerialBlob(file.getBytes()))
                        .post(post)
                        .build();
                PostImage saved = postImageRepository.save(postImage);

                PostImageDetailsResponse imageDetailsResponse = imageMapper.imageToDto(saved);
                responses.add(imageDetailsResponse);
            } catch (IOException | SQLException e) {
                throw new RuntimeException(e.getMessage());
            }
        }
        return responses;
    }
}
