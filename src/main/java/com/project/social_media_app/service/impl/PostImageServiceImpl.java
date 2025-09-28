package com.project.social_media_app.service.impl;

import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.PostImage;
import com.project.social_media_app.repository.PostImageRepository;
import com.project.social_media_app.service.PostImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostImageServiceImpl implements PostImageService {
    private final PostImageRepository postImageRepository;

    @Override
    public PostImage findById(Long imageId) {
        return postImageRepository.findById(imageId)
                .orElseThrow(()-> new BusinessException(ErrorCode.IMAGE_NOT_FOUND));
    }
}
