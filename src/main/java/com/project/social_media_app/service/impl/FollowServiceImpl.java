package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.response.UserResponseDto;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Follows;
import com.project.social_media_app.model.User;
import com.project.social_media_app.repository.FollowsRepository;
import com.project.social_media_app.repository.UserRepository;
import com.project.social_media_app.service.FollowService;
import com.project.social_media_app.service.NotificationService;
import com.project.social_media_app.utils.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FollowServiceImpl implements FollowService {
    private final FollowsRepository followsRepository;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final NotificationService notificationService;

    @Override
    public Integer getFollowersCount(Long userId) {
        checkIfUserExists(userId);
        return followsRepository.countByFollowingId(userId);
    }

    @Override
    public Integer getFollowingCount(Long userId) {
        checkIfUserExists(userId);
        return followsRepository.countByFollowerId(userId);
    }

    @Override
    public List<UserResponseDto> getFollowers(Long userId) {
        checkIfUserExists(userId);
        return followsRepository.findByFollowingId(userId)
                .stream()
                .map(Follows::getFollower)
                .map(userMapper::toDtoResponse)
                .toList();
    }

    @Override
    public List<UserResponseDto> getFollowing(Long userId) {
        checkIfUserExists(userId);
        return followsRepository.findByFollowerId(userId)
                .stream()
                .map(Follows::getFollowing)
                .map(userMapper::toDtoResponse)
                .toList();
    }

    @Override
    public void followUser(Long myId, Long targetId) {
        User me = userRepository.findById(myId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        User target = userRepository.findById(targetId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND, "Target user not found"));

        if (me.getId().equals(target.getId())) {
            throw new BusinessException(ErrorCode.UN_EXPECTED_FOLLOW, "You Can't Follow Yourself");
        }
        boolean alreadyFollowed = followsRepository.existsByFollowerIdAndFollowingId(myId, targetId);
        if (alreadyFollowed) {
            throw new BusinessException(ErrorCode.UN_EXPECTED_FOLLOW, "You are already following this user!");
        }
        Follows follow = Follows.builder()
                .follower(me)
                .following(target)
                .build();
        followsRepository.save(follow);
        notificationService.FollowNotificationRequest(me,target);
    }

    @Override
    public void unfollowUser(Long myId, Long targetId) {
        checkIfUserExists(myId);
        checkIfUserExists(targetId);
        int deletedCount = followsRepository.deleteByFollowerIdAndFollowingId(myId, targetId);
        if (deletedCount == 0) {
            throw new BusinessException(ErrorCode.UN_EXPECTED_FOLLOW);
        }
    }

    @Override
    public boolean isFollowing(Long myId, Long targetId) {
        checkIfUserExists(myId);
        checkIfUserExists(targetId);
        return followsRepository.existsByFollowerIdAndFollowingId(myId, targetId);
    }


    private void checkIfUserExists(Long id) {
        if (!userRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }
    }
}
