package com.project.social_media_app.service;

import com.project.social_media_app.dto.response.LikeResponse;
import com.project.social_media_app.dto.response.UserResponseDto;

import java.util.List;

public interface LikeService {
    LikeResponse likePost(Long postId, Long userId);

    void unlikePost(Long postId, Long userId);

    // يجيب عدد اللايكات
    Integer countLikes(Long postId);

    // يجيب الناس اللي عملوا لايك
    List<UserResponseDto> getUsersWhoLikedPost(Long postId);

    // يتأكد إذا يوزر عامل لايك
    boolean isPostLikedByUser(Long postId, Long userId);
}


