package com.project.social_media_app.service;

import com.project.social_media_app.dto.response.UserResponseDto;

import java.util.List;

public interface FollowService {
    Integer getFollowersCount(Long userId);

    Integer getFollowingCount(Long userId);

    List<UserResponseDto> getFollowers(Long userId);

    List<UserResponseDto> getFollowing(Long userId);

    void followUser(Long myId, Long targetId);

    void unfollowUser(Long myId, Long targetId);

    boolean isFollowing(Long myId, Long targetId);
}
