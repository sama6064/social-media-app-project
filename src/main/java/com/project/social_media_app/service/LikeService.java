package com.project.social_media_app.service;

import com.project.social_media_app.dto.request.LikeRequest;
import com.project.social_media_app.dto.response.LikeResponse;
import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.model.Like;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.User;

import java.util.List;

public interface LikeService {
    LikeResponse likePost(LikeRequest request, Long userId);

    void unlikePost(LikeRequest request, Long userId);

    Integer countLikes(Long postId);

    List<UserResponseDto> getUsersWhoLikedPost(Long postId);

    boolean isPostLikedByUser(LikeRequest request, Long userId);
}


