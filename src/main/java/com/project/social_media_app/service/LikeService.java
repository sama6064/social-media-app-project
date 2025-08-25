package com.project.social_media_app.service;

import com.project.social_media_app.dto.response.LikeResponse;
import com.project.social_media_app.dto.response.UserBasicInfoResponse;
import com.project.social_media_app.dto.response.UserResponseDto;

import java.util.List;

public interface LikeService {
    LikeResponse likePost(Long postId, Long userId);

    void unlikePost(Long postId, Long userId);

    Integer countLikes(Long postId);

    List<UserBasicInfoResponse> getUsersWhoLikedPost(Long postId);

    boolean isPostLikedByUser(Long postId, Long userId);
}


